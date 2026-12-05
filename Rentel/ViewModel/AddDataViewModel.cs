using Rentel.Model;
using Rentel.View;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Diagnostics.Contracts;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Input;

namespace Rentel.ViewModel
{

    public class AddDataViewModel : Base
    {
        private DateTime? _date;
        private string _title;

        private int _selectedItem;
        private string _remarks;
        private int _amount;

        public string Remarks
        {
            get { return _remarks; }
            set
            {
                _remarks = value;
                OnPropertyChanged("Remarks");
            }
        }

        public int Amount
        {
            get { return _amount; }
            set {
                _amount = value;
                OnPropertyChanged("Amount");
            }
        }
        
        public int SelectedItem
        {
            get { return _selectedItem; }
            set
            {
                _selectedItem = value;
                OnPropertyChanged("SelectedItem");
            }
        }

        public string Title
        {

            get { return _title; }
            set
            {
                if (_title != value)
                {
                    _title = value;
                    OnPropertyChanged();
                }
            }
        }

        public DateTime? Date
        {
            get { return _date; }
            set
            {
                _date = value;
                OnPropertyChanged();
                Title = value?.ToString();
            }
        }


        private ICommand _cli;
        public ICommand Cli
        {
            get { return _cli; }
            set
            {
                if (_cli != value)
                {
                    _cli = value;
                    OnPropertyChanged();
                }
            }
        }

        void DoAdd()
        {
            if (_selectedItem==0)
            {
                MessageBox.Show("请选择房间", "警告", MessageBoxButton.OK, MessageBoxImage.Warning);
                return;
            }
            else if (!_date.HasValue)
            {
                MessageBox.Show("请选择日期", "警告", MessageBoxButton.OK, MessageBoxImage.Warning);
                return;
            }
            else if (_amount.GetType()!=typeof(int))
            {
                MessageBox.Show("请输入金额", "警告", MessageBoxButton.OK, MessageBoxImage.Warning);
                return;
            }
            else
            {
                string mesString = "确认信息:\n" +
                    $"日期:{_date:yyyy-MM-dd}\n房号:{_selectedItem}\n金额:{_amount}\n备注:{_remarks}";
                MessageBoxResult res=  MessageBox.Show(mesString ,"新增付款信息",MessageBoxButton.YesNo, MessageBoxImage.Question);
                if (res==MessageBoxResult.Yes)
                {
                    AddData(_selectedItem);
                }
                else
                {
                    return;
                }
                
            }
        }
        public AddDataViewModel()
        {
            //Cli = new RelayCommand(o => AddData(_selectedItem)); // 在命令执行时添加数据
            Cli = new RelayCommand(o => DoAdd());
        }

        //向数据库添加数据
        void AddData(int num)
        {
            //string query = "insert into payment (contract_number,amount,payment_date,add_date,remarks) " +
            //    $"select id,rental*payment_type,'{_date:yyyy-mm-dd}','{datetime.now:yyyy-mm-dd hh:mm:ss}','{_remarks}' from contract c where room_number={num} "+
            //    $"order by {_date:yyyy-mm-dd} - c.start_date limit 1;";
            //commviewmodel.sd.db.insert(query);

            string query = "INSERT INTO Payment (Contract_number,Amount,Payment_date,Add_date,Remarks) " +
                $"select ID,'{_amount}','{_date:yyyy-MM-dd}','{DateTime.Now:yyyy-MM-dd HH:mm:ss}','{_remarks}' FROM Contract c where Room_number={num} " +
                $"ORDER BY {_date:yyyy-MM-dd} - c.Start_date LIMIT 1;";
            CommViewModel.sd.db.Insert(query);
        }

      


    }
}
