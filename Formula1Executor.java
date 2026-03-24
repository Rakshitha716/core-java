class Formula1Executor {

public static void main(String[] args) {

// Mercedes
Formula1 mercedes = new Formula1();
mercedes.teamId = 1;
mercedes.teamName = "Mercedes";

Franchise toto = new Franchise();
toto.franchiseId = 101;
toto.ownerName = "Toto Wolff";

mercedes.franchise = toto;
mercedes.getTeamDetails();


// RedBull
Formula1 redBull = new Formula1();
redBull.teamId = 2;
redBull.teamName = "Red Bull";

Franchise horner = new Franchise();
horner.franchiseId = 102;
horner.ownerName = "Christian Horner";

redBull.franchise = horner;
redBull.getTeamDetails();


// Ferrari
Formula1 ferrari = new Formula1();
ferrari.teamId = 3;
ferrari.teamName = "Ferrari";

Franchise vasseur = new Franchise();
vasseur.franchiseId = 103;
vasseur.ownerName = "Fred Vasseur";

ferrari.franchise = vasseur;
ferrari.getTeamDetails();


// McLaren
Formula1 mclaren = new Formula1();
mclaren.teamId = 4;
mclaren.teamName = "McLaren";

Franchise zak = new Franchise();
zak.franchiseId = 104;
zak.ownerName = "Zak Brown";

mclaren.franchise = zak;
mclaren.getTeamDetails();


// Alpine
Formula1 alpine = new Formula1();
alpine.teamId = 5;
alpine.teamName = "Alpine";

Franchise renault = new Franchise();
renault.franchiseId = 105;
renault.ownerName = "Renault Group";

alpine.franchise = renault;
alpine.getTeamDetails();


// Aston Martin
Formula1 astonMartin = new Formula1();
astonMartin.teamId = 6;
astonMartin.teamName = "Aston Martin";

Franchise stroll = new Franchise();
stroll.franchiseId = 106;
stroll.ownerName = "Lawrence Stroll";

astonMartin.franchise = stroll;
astonMartin.getTeamDetails();


// AlphaTauri
Formula1 alphaTauri = new Formula1();
alphaTauri.teamId = 7;
alphaTauri.teamName = "AlphaTauri";

Franchise tauriOwner = new Franchise();
tauriOwner.franchiseId = 107;
tauriOwner.ownerName = "Red Bull GmbH";

alphaTauri.franchise = tauriOwner;
alphaTauri.getTeamDetails();


// Williams
Formula1 williams = new Formula1();
williams.teamId = 8;
williams.teamName = "Williams";

Franchise dorilton = new Franchise();
dorilton.franchiseId = 108;
dorilton.ownerName = "Dorilton Capital";

williams.franchise = dorilton;
williams.getTeamDetails();


// Haas
Formula1 haas = new Formula1();
haas.teamId = 9;
haas.teamName = "Haas";

Franchise gene = new Franchise();
gene.franchiseId = 109;
gene.ownerName = "Gene Haas";

haas.franchise = gene;
haas.getTeamDetails();


// Alfa Romeo
Formula1 alfaRomeo = new Formula1();
alfaRomeo.teamId = 10;
alfaRomeo.teamName = "Alfa Romeo";

Franchise sauber = new Franchise();
sauber.franchiseId = 110;
sauber.ownerName = "Sauber Group";

alfaRomeo.franchise = sauber;
alfaRomeo.getTeamDetails();


// continue same pattern until 20 teams
}
}