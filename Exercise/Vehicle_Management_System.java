package Exercise;

class vehicle
{
    int license_number=4206;
    String brands="TATA";
    int rental_cost=300000;
}

class Cars extends vehicle
{
    double mileage=20.4;
    public void display_info()
    {
        System.out.println(license_number+" : "+brands+" : "+rental_cost+"  "  + mileage );
    }
}


class Trucks extends vehicle
{
    int payload_capacity =2000 ;

    public void display_info()
    {
        System.out.println(license_number+" : "+brands+" : "+rental_cost+"  "  + payload_capacity );
    }
}


class Motorcycles extends vehicle 
{
    String engine_type = "Petrol";
    public void display_info()
    {
        System.out.println(license_number+" : "+brands+" : "+rental_cost+"  "  + engine_type +"");
    }
}

public class Vehicle_Management_System {
    public static void main(String[] args) {

        Cars objCars =new Cars();
        objCars.display_info();

        Trucks objtTrucks =new Trucks();
        objtTrucks.display_info();

        Motorcycles objmMotorcycles =new Motorcycles();
        objmMotorcycles.display_info();

     
    }
    
}
