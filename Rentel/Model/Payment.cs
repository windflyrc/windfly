using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace Rentel.Model
{
    internal class Payment
    {
        public int room_number { get; set; }
        public int amount { get; set; }
        public DateTime payment_date { get; set; }
        public DateTime add_date { get; set; }
        public string remarks { get; set; }
        public string contract_number { get; set; }



    }
}
