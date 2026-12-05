using Rentel.Model;
using Rentel.ViewModel;
using System;
using System.Collections.Generic;
using System.Data;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Controls.Primitives;

namespace Rentel.Utils
{
    public class SelectData
    {
        public Database_control db;
        //从数据库提取，实例化房间类----------------------------------------------
        List<Rooms> RoomData()
        {
            List<Rooms> rooms = new List<Rooms>();
            DataTable temptable = RoomTabal();
            foreach (DataRow item in temptable.Rows)
            {
                Rooms roomData = new Rooms
                {
                    Room_number = Convert.ToInt32(item["Room_number"]),
                    Room_size = Convert.ToInt32(item["Room_size"]),
                    Room_type = Convert.ToInt32(item["Room_type"])
                };
                rooms.Add(roomData);
            }
            return rooms;
        }
        public int[] RoomIndex()
        {
            List<Rooms> rooms = RoomData();
            int[] index = new int[rooms.Count];
            for (int i = 0; i < rooms.Count; i++)
            {
                index[i] = rooms[i].Room_number;
            }
            Array.Sort(index);
            return index;
        }
        public DataTable RoomTabal()
        {
            db = new Database_control();
            return db.Select("Rooms");
        }

        //从数据库提取，并实例化合同类----------------------------------------------

        public DataTable ContractTable()
        {
            db = new Database_control();
            return db.Select("Contract");
        }

        List<Contracts> ContractData()
        {
            List<Contracts> contracts = new List<Contracts>();
            DataTable temptable = ContractTable();
            foreach (DataRow item in temptable.Rows)
            {
                Contracts contractData = new Contracts
                {
                    Room_number = item["Room_number"] != DBNull.Value ? Convert.ToInt32(item["Room_number"]) : default(int),
                    Start_date = item["Start_date"] != DBNull.Value ? Convert.ToDateTime(item["Start_date"]) : default(DateTime),
                    Payment_day = item["Payment_day"] != DBNull.Value ? Convert.ToInt32(item["Payment_day"]) : default(int),
                    Duration = item["Duration"] != DBNull.Value ? Convert.ToInt32(item["Duration"]) : default(int),
                    Rental = item["Rental"] != DBNull.Value ? Convert.ToInt32(item["Rental"]) : default(int),
                    Deposit = item["Deposit"] != DBNull.Value ? Convert.ToInt32(item["Deposit"]) : default(int),
                    Payment_type = item["Payment_type"] != DBNull.Value ? Convert.ToInt32(item["Payment_type"]) : default(int),
                    ID = item["ID"] != DBNull.Value ? Convert.ToString(item["ID"]) : default(string),
                };
                contracts.Add(contractData);
            }

            return contracts;
        }


        //获得处理好的     房间     信息Datatable
        public DataTable GetRoomTable()
        {
            List<Rooms> rooms = RoomData();
            DataTable dataTable = ToDataTable<Rooms>(rooms);
            dataTable.Columns["Room_number"].ColumnName = "房间号";
            dataTable.Columns["Room_size"].ColumnName = "房间面积";
            dataTable.Columns["Room_type"].ColumnName = "卧室数量";
            return dataTable;
        }

        //获得处理好的     合同     信息
        //public DataTable GetContractTable(int num)
        //{
        //    List<Contracts> conList = ContractData();
        //    var s = conList.Where(c=>c.Room_number == num).ToList();
        //    return ToDataTable<Contracts>(s);
        //}
        public DataTable GetContractTable(int num)
        {
            db = new Database_control();
            string query = "SELECT ID as 合同编号,Room_number as 房号,Rental as 租金,Deposit as 押金,Start_date as 签约时间, payment_day as 交租日期, Duration as 合同时长,Payment_type as 付款月数,\n" +
                            "(CASE when date(Start_date,'+' ||Duration || ' month')<DATE('now') then '已结束' else '存续期' end) 合同状态\n" +
                            "FROM Contract\n" +
                            $"where Room_number={num}\n";
            return db.Select(query, 1);
        }

        //获得处理好的     payment    信息
        public DataTable GetPayment(int num)
        {
            db = new Database_control();
            string query = " SELECT p.Amount as 金额,c.Room_number as 房号,p.Payment_date as 付款时间,p.Add_date as 添加时间, p.Remarks as 备注,c.ID as 合同号 " +
                "FROM Payment AS p JOIN Contract AS c ON c.ID = p.Contract_number " +
                $"WHERE c.Room_number = {num}";
            Console.WriteLine(query);
            DataTable dataTable = db.Select(query, 1);
            return dataTable;
        }




        /// <summary>
        /// 工具方法，将List转换成DatataTable
        /// </summary>
        /// <typeparam name="T"></typeparam>
        /// <param name="items"></param>
        /// <returns></returns>
        public static DataTable ToDataTable<T>(List<T> items)
        {
            DataTable dataTable = new DataTable(typeof(T).Name);

            // 获取所有属性
            var properties = typeof(T).GetProperties();
            foreach (var prop in properties)
            {
                dataTable.Columns.Add(prop.Name, Nullable.GetUnderlyingType(prop.PropertyType) ?? prop.PropertyType);
            }

            foreach (var item in items)
            {
                var values = new object[properties.Length];
                for (int i = 0; i < properties.Length; i++)
                {
                    values[i] = properties[i].GetValue(item, null);
                }
                dataTable.Rows.Add(values);
            }

            return dataTable;
        }

        /// <summary>
        /// 获取欢迎页面信息
        /// </summary>
        /// <param name="reference">返回代码，0：返回未交房租的房间
        ///                                   1：返回未租出房信息
        /// </param>
        /// <returns>返回房间信息为String的List</returns>
        public List<string> GetWelcomeInfo(int reference)
        {
            List<string> li = new List<string>();
            db = new Database_control();
            string query = "SELECT *,date(Start_date,'+' ||duration||' month') End_contract,(\n" +
                            "CASE\n" +
                            "WHEN strftime('%Y%m',payment_date)=strftime('%Y%m','now') THEN 1 ELSE 0\n" +
                            "END\n" +
                            ") Paied,\n" +
                            "(CASE\n" +
                            "WHEN date(Start_date,'+' ||duration||' month')<date('now') THEN 1 ELSE 0\n" +
                            "END\n" +
                            ") Empty_room\n" +
                            "FROM(\n" +
                            "WITH LatestPayments AS (\n" +
                            "SELECT p.*, c.Room_number,\n" +
                            "ROW_NUMBER() OVER (PARTITION BY c.Room_number ORDER BY date(p.Payment_date) DESC) as rn\n" +
                            "FROM Payment p\n" +
                            "JOIN Contract c ON p.Contract_number = c.ID\n" +
                            "),\n" +
                            "LatestContracts AS (\n" +
                            "SELECT c.*,\n" +
                            "ROW_NUMBER() OVER (PARTITION BY c.Room_number ORDER BY c.start_date DESC) as rn\n" +
                            "FROM Contract c\n" +
                            ")\n" +
                            "SELECT lc.room_number, lc.ID, lc.start_date, lc.payment_day, lc.duration, lp.contract_number,lp.amount,lp.payment_date\n" +
                            "FROM LatestContracts lc\n" +
                            "LEFT JOIN LatestPayments lp ON lc.ID = lp.Contract_number AND lp.rn = 1\n" +
                            "WHERE lc.rn = 1\n" +
                            ")\n";
            DataTable dataTable = db.Select(query, 1);
            switch (reference)
            {
                case 0:
                    foreach (DataRow row in dataTable.Rows)
                    {
                        if (Convert.ToInt16(row["Paied"]) == 0 && Convert.ToInt16(row["Empty_room"]) == 0)
                        {
                            li.Add(Convert.ToString(row["Room_number"]));
                        }
                    }
                    return li;
                case 1:
                    foreach (DataRow row in dataTable.Rows)
                    {
                        if (Convert.ToInt16(row["Empty_room"]) == 1)
                        {
                            li.Add(Convert.ToString(row["Room_number"]));
                        }
                    }
                    return li;
            }

            return null;


        }

    }
}
