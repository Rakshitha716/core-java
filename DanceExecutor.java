class DanceExecutor {

public static void main(String[] args) {

// Bharatanatyam
Dance bharatanatyam = new Dance();
bharatanatyam.danceId = 1;
bharatanatyam.danceName = "Bharatanatyam";

Form classicalForm = new Form();
classicalForm.formId = 101;
classicalForm.formName = "Classical";

bharatanatyam.form = classicalForm;
bharatanatyam.getDanceDetails();


// Kathak
Dance kathak = new Dance();
kathak.danceId = 2;
kathak.danceName = "Kathak";

Form northIndianForm = new Form();
northIndianForm.formId = 102;
northIndianForm.formName = "North Indian Classical";

kathak.form = northIndianForm;
kathak.getDanceDetails();


// Kuchipudi
Dance kuchipudi = new Dance();
kuchipudi.danceId = 3;
kuchipudi.danceName = "Kuchipudi";

Form andhraForm = new Form();
andhraForm.formId = 103;
andhraForm.formName = "Andhra Classical";

kuchipudi.form = andhraForm;
kuchipudi.getDanceDetails();


// Odissi
Dance odissi = new Dance();
odissi.danceId = 4;
odissi.danceName = "Odissi";

Form odishaForm = new Form();
odishaForm.formId = 104;
odishaForm.formName = "Odisha Classical";

odissi.form = odishaForm;
odissi.getDanceDetails();


// Kathakali
Dance kathakali = new Dance();
kathakali.danceId = 5;
kathakali.danceName = "Kathakali";

Form keralaForm = new Form();
keralaForm.formId = 105;
keralaForm.formName = "Kerala Classical";

kathakali.form = keralaForm;
kathakali.getDanceDetails();


// Manipuri
Dance manipuri = new Dance();
manipuri.danceId = 6;
manipuri.danceName = "Manipuri";

Form manipurForm = new Form();
manipurForm.formId = 106;
manipurForm.formName = "Manipur Classical";

manipuri.form = manipurForm;
manipuri.getDanceDetails();


// Mohiniyattam
Dance mohiniyattam = new Dance();
mohiniyattam.danceId = 7;
mohiniyattam.danceName = "Mohiniyattam";

Form feminineForm = new Form();
feminineForm.formId = 107;
feminineForm.formName = "Feminine Classical";

mohiniyattam.form = feminineForm;
mohiniyattam.getDanceDetails();


// Sattriya
Dance sattriya = new Dance();
sattriya.danceId = 8;
sattriya.danceName = "Sattriya";

Form assamForm = new Form();
assamForm.formId = 108;
assamForm.formName = "Assam Classical";

sattriya.form = assamForm;
sattriya.getDanceDetails();


// Bhangra
Dance bhangra = new Dance();
bhangra.danceId = 9;
bhangra.danceName = "Bhangra";

Form folkPunjab = new Form();
folkPunjab.formId = 109;
folkPunjab.formName = "Punjab Folk";

bhangra.form = folkPunjab;
bhangra.getDanceDetails();


// Garba
Dance garba = new Dance();
garba.danceId = 10;
garba.danceName = "Garba";

Form gujaratFolk = new Form();
gujaratFolk.formId = 110;
gujaratFolk.formName = "Gujarat Folk";

garba.form = gujaratFolk;
garba.getDanceDetails();


// Ghoomar
Dance ghoomar = new Dance();
ghoomar.danceId = 11;
ghoomar.danceName = "Ghoomar";

Form rajasthanFolk = new Form();
rajasthanFolk.formId = 111;
rajasthanFolk.formName = "Rajasthan Folk";

ghoomar.form = rajasthanFolk;
ghoomar.getDanceDetails();


// Lavani
Dance lavani = new Dance();
lavani.danceId = 12;
lavani.danceName = "Lavani";

Form maharashtraFolk = new Form();
maharashtraFolk.formId = 112;
maharashtraFolk.formName = "Maharashtra Folk";

lavani.form = maharashtraFolk;
lavani.getDanceDetails();


// Yakshagana
Dance yakshagana = new Dance();
yakshagana.danceId = 13;
yakshagana.danceName = "Yakshagana";

Form karnatakaForm = new Form();
karnatakaForm.formId = 113;
karnatakaForm.formName = "Karnataka Traditional";

yakshagana.form = karnatakaForm;
yakshagana.getDanceDetails();


// Dollu Kunitha
Dance dolluKunitha = new Dance();
dolluKunitha.danceId = 14;
dolluKunitha.danceName = "Dollu Kunitha";

Form drumDance = new Form();
drumDance.formId = 114;
drumDance.formName = "Drum Dance";

dolluKunitha.form = drumDance;
dolluKunitha.getDanceDetails();


// HipHop
Dance hiphop = new Dance();
hiphop.danceId = 15;
hiphop.danceName = "HipHop";

Form streetDance = new Form();
streetDance.formId = 115;
streetDance.formName = "Street Dance";

hiphop.form = streetDance;
hiphop.getDanceDetails();


// Salsa
Dance salsa = new Dance();
salsa.danceId = 16;
salsa.danceName = "Salsa";

Form latinDance = new Form();
latinDance.formId = 116;
latinDance.formName = "Latin Dance";

salsa.form = latinDance;
salsa.getDanceDetails();


// Ballet
Dance ballet = new Dance();
ballet.danceId = 17;
ballet.danceName = "Ballet";

Form westernClassical = new Form();
westernClassical.formId = 117;
westernClassical.formName = "Western Classical";

ballet.form = westernClassical;
ballet.getDanceDetails();


// Contemporary
Dance contemporary = new Dance();
contemporary.danceId = 18;
contemporary.danceName = "Contemporary";

Form modernDance = new Form();
modernDance.formId = 118;
modernDance.formName = "Modern Dance";

contemporary.form = modernDance;
contemporary.getDanceDetails();


// Tap Dance
Dance tapDance = new Dance();
tapDance.danceId = 19;
tapDance.danceName = "Tap Dance";

Form rhythmDance = new Form();
rhythmDance.formId = 119;
rhythmDance.formName = "Rhythmic Dance";

tapDance.form = rhythmDance;
tapDance.getDanceDetails();


// Break Dance
Dance breakDance = new Dance();
breakDance.danceId = 20;
breakDance.danceName = "Break Dance";

Form bboyForm = new Form();
bboyForm.formId = 120;
bboyForm.formName = "B-Boy Style";

breakDance.form = bboyForm;
breakDance.getDanceDetails();

}
}