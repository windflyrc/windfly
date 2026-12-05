using Rentel.View;
using Rentel.ViewModel;
using System.ComponentModel;
using System.Runtime.CompilerServices;
using System.Windows.Input;
using Rentel.Model;
using System.Collections.Generic;
using System.Data;
using System;
using Rentel.Utils;

namespace Rentel.ViewModel
{

    public class MainViewModel : Base
    {
        public CommViewModel commViewModel { get; set; }
        public AddDataViewModel addDataViewModel { get; set; }

        public DetailViewModel detailViewModel { get; set; }
        private object _currentView;
        public object CurrentView
        {
            get { return _currentView; }
            set
            {
                _currentView = value;
                OnPropertyChanged();
            }
        }

        public ICommand ShowDetailView { get; }
        public ICommand ShowAddDataView { get; }
        public ICommand ShowWelcomeCommand { get; }  // 新增

        public MainViewModel()
        {
            commViewModel = new CommViewModel();
            detailViewModel = new DetailViewModel();
            addDataViewModel = new AddDataViewModel();
            ShowDetailView = new RelayCommand(o => CurrentView = detailViewModel);
            ShowAddDataView = new RelayCommand(o => CurrentView = addDataViewModel);
            ShowWelcomeCommand = new RelayCommand(o => CurrentView = new WelcomeViewModel()); // 新增
            if (CurrentView == null)
            {
                CurrentView = new WelcomeViewModel();
            }

        }





    }


}
