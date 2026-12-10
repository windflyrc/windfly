using System;
using System.Collections.Generic;
using System.Data;
using System.Data.SqlClient;
using System.Data.SQLite;
using System.Linq;
using System.Windows.Documents;
using System.Xml.Linq;

namespace Rentel.Utils
{


    // 数据库操作类
    public class Database_control
    {
        private static readonly object _initLock = new object();
        private static bool _initialized = false;

        private static string GetDbPath()
        {
            return System.IO.Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "rent.db");
        }

        // 创建一个数据库连接
        private SQLiteConnection Conn()
        {
            EnsureDatabaseInitialized();
            string connectionString = $"Data Source={GetDbPath()};Version=3;";
            SQLiteConnection conn = new SQLiteConnection(connectionString);
            return conn;
        }

        /// <summary>
        /// 首次连接时自动创建 SQLite 数据库文件及表结构
        /// </summary>
        public static void EnsureDatabaseInitialized()
        {
            if (_initialized) return;
            lock (_initLock)
            {
                if (_initialized) return;
                string dbPath = GetDbPath();
                string dir = System.IO.Path.GetDirectoryName(dbPath);
                if (!string.IsNullOrEmpty(dir) && !System.IO.Directory.Exists(dir))
                {
                    System.IO.Directory.CreateDirectory(dir);
                }
                if (!System.IO.File.Exists(dbPath))
                {
                    SQLiteConnection.CreateFile(dbPath);
                }

                string[] ddlStatements =
                {
                    @"CREATE TABLE IF NOT EXISTS Rooms (
                        ID INTEGER PRIMARY KEY UNIQUE NOT NULL,
                        Room_number INTEGER,
                        Room_size INTEGER,
                        Room_type INTEGER
                    );",
                    @"CREATE TABLE IF NOT EXISTS Contract (
                        ID NUMERIC PRIMARY KEY UNIQUE NOT NULL,
                        Start_date DATE,
                        Payment_day INTEGER,
                        Duration INTEGER,
                        Rental INTEGER,
                        Deposit INTEGER,
                        Payment_type INTEGER,
                        Room_number INTEGER
                    );",
                    @"CREATE TABLE IF NOT EXISTS Payment (
                        ID INTEGER PRIMARY KEY UNIQUE NOT NULL,
                        Contract_number NUMERIC,
                        Amount INTEGER,
                        Payment_date DATE,
                        Remarks TEXT,
                        Add_date DATE
                    );"
                };

                using (SQLiteConnection conn = new SQLiteConnection($"Data Source={dbPath};Version=3;"))
                {
                    conn.Open();
                    foreach (string sql in ddlStatements)
                    {
                        using (SQLiteCommand cmd = new SQLiteCommand(sql, conn))
                        {
                            cmd.ExecuteNonQuery();
                        }
                    }
                }
                _initialized = true;
            }
        }
        
        /// <summary>
        /// 自定义插入数据
        /// </summary>
        /// <param name="query">自定义SQL语句</param>
        public void Insert(string query)
        {
            try
            {
                using (SQLiteConnection conn = Conn())
                {
                    conn.Open();
                    int res=new SQLiteCommand(query, conn).ExecuteNonQuery();
                    Console.WriteLine(res);
                }
            }
            catch (Exception ex)
            {
                // 输出异常信息和堆栈信息
                Console.WriteLine("An error occurred: " + ex.Message);
                Console.WriteLine("Stack trace: " + ex.StackTrace);
                
            }
        }

        // 方法：插入数据
        /// <summary>
        /// 向数据表插入值
        /// eg. Insert("dogs", ("Age", 5), ("Name", "Nancy"), ("Colour", 1));
        /// </summary>
        /// <param name="tableName">数据表名</param>
        /// <param name="columnValuePairs">具体数据</param>
        /// <example>
        /// <code>
        /// Insert("dogs", ("Age", 5), ("Name", "Nancy"), ("Colour", 1));
        /// </code>
        /// </example>
        public void Insert(string tableName, params (string column, object value)[] columnValuePairs)
        {
            // 构建SQL插入语句
            string columnsPart = string.Join(", ", columnValuePairs.Select(pair => pair.column));
            string parametersPart = string.Join(", ", columnValuePairs.Select(pair => "@" + pair.column));
            string insertQuery = $"INSERT INTO {tableName} ({columnsPart}) VALUES ({parametersPart})";

            try
            {
                // 使用 using 块确保资源释放
                using (SQLiteConnection conn = Conn())
                {
                    // 打开数据库连接
                    conn.Open();
                    SQLiteCommand insertCmd = new SQLiteCommand(insertQuery, conn);

                    // 添加参数
                    foreach (var (column, value) in columnValuePairs)
                    {
                        insertCmd.Parameters.AddWithValue("@" + column, value);
                    }

                    // 执行插入操作
                    int result = insertCmd.ExecuteNonQuery();
                    Console.WriteLine(result);
                }
            }
            catch (Exception ex)
            {
                // 输出异常信息和堆栈信息
                Console.WriteLine("An error occurred: " + ex.Message);
                Console.WriteLine("Stack trace: " + ex.StackTrace);
            }
        }

        /// <summary>
        /// 自定义查询，参数直接填写SQL语句
        /// </summary>
        /// <param name="query">直接填写自定义的SQL语句</param>
        /// <returns></returns>
        public DataTable Select(string query , int num)
        {
            DataTable dt = new DataTable();
            try
            {
                using (SQLiteConnection conn = Conn())
                {
                    conn.Open();
                    SQLiteDataAdapter adp=new SQLiteDataAdapter(query, conn);
                    adp.Fill(dt);

                }
                return dt;
            }
            catch (Exception ex)
            {
                // 输出异常信息和堆栈信息
                Console.WriteLine("An error occurred: " + ex.Message);
                Console.WriteLine("Stack trace: " + ex.StackTrace);
                return null;
            }
        }
        // 方法：查询数据
        // 方法：查询数据并打印表头
        public DataTable Select(string table, string where = null)
        {
            DataTable dt = new DataTable();
            List<object> list = new List<object>();
            try
            {

                // 使用 using 块确保资源释放
                using (SQLiteConnection conn = Conn())
                {
                    // 打开数据库连接
                    conn.Open();
                    string query = $"SELECT * FROM {table}";
                    if (!string.IsNullOrWhiteSpace(where ?? string.Empty))
                    {
                        query += $" where {where}";
                    }
                    SQLiteCommand selectCmd = new SQLiteCommand(query, conn);
                    SQLiteCommand selectCmd2 = new SQLiteCommand(query, conn);
                    SQLiteDataReader reader = selectCmd.ExecuteReader();
                    SQLiteDataAdapter adp = new SQLiteDataAdapter(selectCmd2);

                    // 获取列数
                    int columnCount = reader.FieldCount;
                    int[] columnWidths = new int[columnCount];

                    // 计算每列的最大宽度
                    for (int i = 0; i < columnCount; i++)
                    {
                        columnWidths[i] = reader.GetName(i).Length;
                    }
                    while (reader.Read())
                    {
                        for (int i = 0; i < columnCount; i++)
                        {
                            int fieldLength = reader[i].ToString().Length;
                            if (fieldLength > columnWidths[i])
                            {
                                columnWidths[i] = fieldLength;
                            }
                        }
                    }
                    reader.Close();

                    // 重新执行查询
                    reader = selectCmd.ExecuteReader();

                    // 打印表头
                    for (int i = 0; i < columnCount; i++)
                    {
                        Console.Write(reader.GetName(i).PadRight(columnWidths[i] + 2));
                    }
                    Console.WriteLine();

                    // 打印分隔线
                    for (int i = 0; i < columnCount; i++)
                    {
                        Console.Write(new string('-', columnWidths[i]) + "  ");
                    }
                    Console.WriteLine();

                    // 打印查询结果
                    while (reader.Read())
                    {
                        for (int i = 0; i < columnCount; i++)
                        {
                            list.Add(reader[i]);
                            Console.Write(reader[i].ToString().PadRight(columnWidths[i] + 2));
                        }
                        Console.WriteLine();
                    }
                    adp.Fill(dt);
                }
                return dt;
            }
            catch (Exception ex)
            {
                // 输出异常信息和堆栈信息
                Console.WriteLine("An error occurred: " + ex.Message);
                Console.WriteLine("Stack trace: " + ex.StackTrace);
                return null;
            }
        }


        public void Delete(string tableName, object columnName, object value)
        {
            // SQL 删除语句
            string deleteQuery = $"DELETE FROM {tableName} WHERE {columnName} = @value";

            try
            {
                // 使用 using 块确保资源释放
                using (SQLiteConnection conn = Conn())
                {
                    // 打开数据库连接
                    conn.Open();
                    SQLiteCommand deleteCmd = new SQLiteCommand(deleteQuery, conn);

                    // 添加参数
                    deleteCmd.Parameters.AddWithValue("@value", value);

                    // 执行删除操作
                    int rowsAffected = deleteCmd.ExecuteNonQuery();
                    Console.WriteLine(deleteCmd.CommandText);
                    if (rowsAffected > 0)
                    {
                        Console.WriteLine($"Successfully deleted record with {columnName} = {value}");
                    }
                    else
                    {
                        Console.WriteLine($"No record found with {columnName} = {value}");
                    }
                }
            }
            catch (Exception ex)
            {
                // 输出异常信息和堆栈信息
                Console.WriteLine("An error occurred: " + ex.Message);
                Console.WriteLine("Stack trace: " + ex.StackTrace);
            }
        }
    }
}
