package project3;

public abstract class Classroom {
    private String BuildingName;
    private int RoomNum;
    private int Capacity;

    void setBuildingName(String BuildingName){
        if("" == BuildingName){
            System.out.println("Invalid Building Name cannot be empty.");
        }
        else{
            this.BuildingName = BuildingName;
        }
    }

    void setRoomNum(int RoomNum){
        if(RoomNum < 0){
            System.out.println("Invalid Room Number cannot be negative");
        }
        else{
            this.RoomNum = RoomNum;
        }
    }

    void setCapacity(int Capacity){
        if(Capacity <= 0){
            System.out.println("Invalid Room Capacity must be greater than zero.");
        }
        else{
            this.Capacity = Capacity;
        }
    }

}
