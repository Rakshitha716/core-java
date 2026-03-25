class AppManager {

// manage application names
private String appNames[]= new String[4];
int index;

public boolean addAppName(String appName) {
boolean isAppAdded = false;
if(appName != null && !appName.isEmpty()){
appNames[index] = appName;
index++;

isAppAdded = true;

}else{

System.out.println(appName + " is invalid ");
}
return isAppAdded;
}


public void getAppNames(){
for(String appName : appNames) {
System.out.println(appName);
}
}
}