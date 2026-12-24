package 第二天;

public class Event {
    private String eventId;
    private String sensorId;
    private int second;
    private int temp10;
    public Event(){

    }
    public Event(String eventId,String sensorId,int second,int temp10){
        setEventId(eventId);
        setSecond(second);
        setSensorId(sensorId);
        setTemp10(temp10);

    }
    public void setEventId(String eventId){
        if(eventId == null || eventId.isEmpty()){
        throw new IllegalArgumentException();
        }
        this.eventId = eventId;
    }
    public void setSensorId(String sensorId){

        this.sensorId = sensorId;
    }
    public void setSecond(int second){
        if(second<0){
            throw new IllegalArgumentException("该数据不能小于0");
        }
        this.second = second;
    }
    public void setTemp10(int temp10){
        this.temp10 = temp10;
    }
    public String getEventId(){

        return eventId;
    }
    public String getSensorId(){

        return sensorId;
    }
    public int getSecond() {

        return second;
    }
    public int getTemp10(){

        return temp10;
    }

    public static void main(String[] args){
        Event e1 = new Event("A001", "S01", 60, 85);

        Event e2 = new Event("A002", "S02", 120, 75);
        System.out.println(e1.getSecond());
        System.out.println(e1.getEventId());
        System.out.println(e1.getTemp10());
        System.out.println(e1.getSensorId());
        System.out.println(e2.getSecond());
        System.out.println(e2.getEventId());
        System.out.println(e2.getTemp10());
        System.out.println(e2.getSensorId());

    }

}
