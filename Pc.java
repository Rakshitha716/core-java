class Pc {
int pcId;
String pcName;
String brand;
Hardware hardware;

public void getPcDetails() {

System.out.println("PC Name : " + pcName);
this.hardware.getHardwareDetails();

}
}

