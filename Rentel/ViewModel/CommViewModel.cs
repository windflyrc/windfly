using Rentel.Utils;
using Rentel.ViewModel;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using System.Timers;
using System.Windows.Threading;

namespace Rentel.View
{
    /// <summary>
    /// 公共变量类，所有面板公共使用的变量
    /// </summary>
    public class CommViewModel : Base
    {

        public static SelectData sd;//静态Select类
        //下拉框及内容
        private int[] _items;
        public int[] Items
        {
            get { return _items; }
            set
            {
                _items = value;
                OnPropertyChanged("Items");
            }
        }


        //时间显示
        private string _currentTime;
        public string CurrentTime
        {
            get { return _currentTime; }
            set { _currentTime = value; OnPropertyChanged(); }
        }
        private Timer _timer;
        public void TimerT()
        {
            _timer = new Timer(30000); // 设置为1秒
            _timer.Elapsed += Timer_Tick;
            _timer.AutoReset = true;
            _timer.Start();
            CurrentTime = DateTime.Now.ToString("今天是：yyyy年MM月dd日，ddd，HH:mm");
        }
        private void Timer_Tick(object sender, EventArgs e)
        {
            CurrentTime = DateTime.Now.ToString("今天是：yyyy年MM月dd日，ddd，HH:mm");
        }


        //显示本月未交房租
        private string _paied;
        public string Paied
        {
            get { return _paied; }
            set { _paied = value; OnPropertyChanged(); }
        }
        
        //显示未租出房间
        private string _emptyRoom;

        public string EmptyRoom
        {
            get { return _emptyRoom; }
            set { _emptyRoom = value; }
        }
        public CommViewModel()
        {
            TimerT();
            sd = new SelectData();
            _items = sd.RoomIndex();
            Paied = "本月" + string.Join(" ", sd.GetWelcomeInfo(0)) + "未交房租";
            EmptyRoom= sd.GetWelcomeInfo(1).Any()? string.Join(",",sd.GetWelcomeInfo(1)) + "尚未出租":"全部房间已出租";
        }

    }
}
