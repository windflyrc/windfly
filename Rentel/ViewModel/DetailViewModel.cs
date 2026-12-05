using System.Data;
using Rentel.View;
using Rentel.Model;
using System.Windows.Documents;
using System;
using Rentel.Utils;
namespace Rentel.ViewModel
{
    public class DetailViewModel : Base
    {
        //定义变量--------------------------------------------------------------------
        private string _selectedItem1;
        private string _selectedItem2;
        private DataTable _contracts;
        public DataTable _rooms;
        private DataTable _payment
            ;

        public DataTable Payment
        {
            get { return _payment; }
            set { _payment = value; OnPropertyChanged("Payment"); }
        }
                
        public DataTable Rooms
        {
            get { return _rooms; }
            set { _rooms = value; OnPropertyChanged(nameof(Rooms)); }
        }

        public DataTable Contracts
        {
            get { return _contracts; }
            set { _contracts = value; OnPropertyChanged("Contracts"); }
        }


        public string SelectedItem1
        {
            get { return _selectedItem1; }
            set
            {
                _selectedItem1 = value;
                Contracts = CommViewModel.sd.GetContractTable(Convert.ToInt32(_selectedItem1));
                OnPropertyChanged("SelectedItem1");
            }
        }
        public string SelectedItem2
        {
            get { return _selectedItem2; }
            set
            {
                _selectedItem2 = value;
                Payment = CommViewModel.sd.GetPayment(Convert.ToInt32(_selectedItem2));
                OnPropertyChanged("SelectedItem2");
                Console.WriteLine(_selectedItem2);
            }
        }

        //构造函数----------------------------------------------------------------
        public DetailViewModel()
        {
            Rooms = CommViewModel.sd.GetRoomTable();
            Contracts = CommViewModel.sd.GetContractTable(Convert.ToInt32(1801));
        }






    }
}
