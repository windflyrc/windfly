using System;

namespace Rentel.Model
{
    public class Contracts
    {
        public string ID { get; set; }
        public DateTime Start_date { get; set; }
        public int Payment_day { get; set; }
        public int Duration { get; set; }
        public int Rental { get; set; }
        public int Deposit { get; set; }
        public int Payment_type { get; set; }
        public int Room_number { get; set; }
    }
}
