class PcExecutor {

public static void main(String[] args) {

// Dell PC
Pc dellPc = new Pc();
dellPc.pcId = 1;
dellPc.pcName = "Dell Inspiron";

Hardware intelProcessor = new Hardware();
intelProcessor.hardwareId = 101;
intelProcessor.hardwareName = "Intel i5 Processor";

dellPc.hardware = intelProcessor;
dellPc.getPcDetails();


// HP PC
Pc hpPc = new Pc();
hpPc.pcId = 2;
hpPc.pcName = "HP Pavilion";

Hardware amdProcessor = new Hardware();
amdProcessor.hardwareId = 102;
amdProcessor.hardwareName = "AMD Ryzen 5";

hpPc.hardware = amdProcessor;
hpPc.getPcDetails();


// Lenovo PC
Pc lenovoPc = new Pc();
lenovoPc.pcId = 3;
lenovoPc.pcName = "Lenovo ThinkPad";

Hardware nvidiaGpu = new Hardware();
nvidiaGpu.hardwareId = 103;
nvidiaGpu.hardwareName = "NVIDIA Graphics Card";

lenovoPc.hardware = nvidiaGpu;
lenovoPc.getPcDetails();


// Asus PC
Pc asusPc = new Pc();
asusPc.pcId = 4;
asusPc.pcName = "Asus ROG";

Hardware gamingGpu = new Hardware();
gamingGpu.hardwareId = 104;
gamingGpu.hardwareName = "RTX 3060 GPU";

asusPc.hardware = gamingGpu;
asusPc.getPcDetails();


// Acer PC
Pc acerPc = new Pc();
acerPc.pcId = 5;
acerPc.pcName = "Acer Aspire";

Hardware ddr4Ram = new Hardware();
ddr4Ram.hardwareId = 105;
ddr4Ram.hardwareName = "8GB DDR4 RAM";

acerPc.hardware = ddr4Ram;
acerPc.getPcDetails();


// Apple PC
Pc applePc = new Pc();
applePc.pcId = 6;
applePc.pcName = "Apple iMac";

Hardware appleChip = new Hardware();
appleChip.hardwareId = 106;
appleChip.hardwareName = "Apple M1 Chip";

applePc.hardware = appleChip;
applePc.getPcDetails();


// Samsung PC
Pc samsungPc = new Pc();
samsungPc.pcId = 7;
samsungPc.pcName = "Samsung Desktop";

Hardware ssdStorage = new Hardware();
ssdStorage.hardwareId = 107;
ssdStorage.hardwareName = "512GB SSD";

samsungPc.hardware = ssdStorage;
samsungPc.getPcDetails();


// MSI PC
Pc msiPc = new Pc();
msiPc.pcId = 8;
msiPc.pcName = "MSI Gaming PC";

Hardware coolingFan = new Hardware();
coolingFan.hardwareId = 108;
coolingFan.hardwareName = "Liquid Cooling System";

msiPc.hardware = coolingFan;
msiPc.getPcDetails();


// Sony PC
Pc sonyPc = new Pc();
sonyPc.pcId = 9;
sonyPc.pcName = "Sony Vaio";

Hardware motherboard = new Hardware();
motherboard.hardwareId = 109;
motherboard.hardwareName = "Intel Motherboard";

sonyPc.hardware = motherboard;
sonyPc.getPcDetails();


// Toshiba PC
Pc toshibaPc = new Pc();
toshibaPc.pcId = 10;
toshibaPc.pcName = "Toshiba Satellite";

Hardware powerSupply = new Hardware();
powerSupply.hardwareId = 110;
powerSupply.hardwareName = "500W Power Supply";

toshibaPc.hardware = powerSupply;
toshibaPc.getPcDetails();


// LG PC
Pc lgPc = new Pc();
lgPc.pcId = 11;
lgPc.pcName = "LG Gram";

Hardware keyboard = new Hardware();
keyboard.hardwareId = 111;
keyboard.hardwareName = "Mechanical Keyboard";

lgPc.hardware = keyboard;
lgPc.getPcDetails();


// Huawei PC
Pc huaweiPc = new Pc();
huaweiPc.pcId = 12;
huaweiPc.pcName = "Huawei MateBook";

Hardware touchpad = new Hardware();
touchpad.hardwareId = 112;
touchpad.hardwareName = "Precision Touchpad";

huaweiPc.hardware = touchpad;
huaweiPc.getPcDetails();


// Dell Gaming PC
Pc alienwarePc = new Pc();
alienwarePc.pcId = 13;
alienwarePc.pcName = "Alienware Aurora";

Hardware highEndGpu = new Hardware();
highEndGpu.hardwareId = 113;
highEndGpu.hardwareName = "RTX 4090 GPU";

alienwarePc.hardware = highEndGpu;
alienwarePc.getPcDetails();


// Asus Gaming PC
Pc tufPc = new Pc();
tufPc.pcId = 14;
tufPc.pcName = "Asus TUF Gaming";

Hardware gamingRam = new Hardware();
gamingRam.hardwareId = 114;
gamingRam.hardwareName = "16GB DDR5 RAM";

tufPc.hardware = gamingRam;
tufPc.getPcDetails();


// Lenovo Gaming PC
Pc legionPc = new Pc();
legionPc.pcId = 15;
legionPc.pcName = "Lenovo Legion";

Hardware fastSsd = new Hardware();
fastSsd.hardwareId = 115;
fastSsd.hardwareName = "1TB NVMe SSD";

legionPc.hardware = fastSsd;
legionPc.getPcDetails();


// Acer Gaming PC
Pc predatorPc = new Pc();
predatorPc.pcId = 16;
predatorPc.pcName = "Acer Predator";

Hardware rgbCabinet = new Hardware();
rgbCabinet.hardwareId = 116;
rgbCabinet.hardwareName = "RGB Cabinet";

predatorPc.hardware = rgbCabinet;
predatorPc.getPcDetails();


// HP Gaming PC
Pc omenPc = new Pc();
omenPc.pcId = 17;
omenPc.pcName = "HP Omen";

Hardware gamingMouse = new Hardware();
gamingMouse.hardwareId = 117;
gamingMouse.hardwareName = "Gaming Mouse";

omenPc.hardware = gamingMouse;
omenPc.getPcDetails();


// Custom PC
Pc customPc = new Pc();
customPc.pcId = 18;
customPc.pcName = "Custom Build";

Hardware waterCooling = new Hardware();
waterCooling.hardwareId = 118;
waterCooling.hardwareName = "Water Cooling Kit";

customPc.hardware = waterCooling;
customPc.getPcDetails();


// Office PC
Pc officePc = new Pc();
officePc.pcId = 19;
officePc.pcName = "Office Desktop";

Hardware basicRam = new Hardware();
basicRam.hardwareId = 119;
basicRam.hardwareName = "4GB RAM";

officePc.hardware = basicRam;
officePc.getPcDetails();


// Student PC
Pc studentPc = new Pc();
studentPc.pcId = 20;
studentPc.pcName = "Student Desktop";

Hardware basicSsd = new Hardware();
basicSsd.hardwareId = 120;
basicSsd.hardwareName = "256GB SSD";

studentPc.hardware = basicSsd;
studentPc.getPcDetails();

}
}