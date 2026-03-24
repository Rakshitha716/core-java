class FactoryExecutor {

    public static void main(String[] args) {

        // Factory 1
        Factory steelWorks = new Factory();
        steelWorks.factoryId = 1;
        steelWorks.factoryName = "Steel Works Factory";

        Machine latheMachine = new Machine();
        latheMachine.machineId = 101;
        latheMachine.machineName = "Lathe Machine";
        latheMachine.type = "Metal";

        steelWorks.machine = latheMachine;
        steelWorks.getFactoryDetails();


        // Factory 2
        Factory autoMotive = new Factory();
        autoMotive.factoryId = 2;
        autoMotive.factoryName = "AutoMotive Factory";

        Machine cncMachine = new Machine();
        cncMachine.machineId = 102;
        cncMachine.machineName = "CNC Machine";
        cncMachine.type = "Precision";

        autoMotive.machine = cncMachine;
        autoMotive.getFactoryDetails();


        // Factory 3
        Factory textileMill = new Factory();
        textileMill.factoryId = 3;
        textileMill.factoryName = "Textile Mill";

        Machine weavingMachine = new Machine();
        weavingMachine.machineId = 103;
        weavingMachine.machineName = "Weaving Machine";
        weavingMachine.type = "Textile";

        textileMill.machine = weavingMachine;
        textileMill.getFactoryDetails();


        // Factory 4
        Factory foodProcessing = new Factory();
        foodProcessing.factoryId = 4;
        foodProcessing.factoryName = "Food Processing Factory";

        Machine mixerMachine = new Machine();
        mixerMachine.machineId = 104;
        mixerMachine.machineName = "Mixer Machine";
        mixerMachine.type = "Food";

        foodProcessing.machine = mixerMachine;
        foodProcessing.getFactoryDetails();


        // Factory 5
        Factory electronics = new Factory();
        electronics.factoryId = 5;
        electronics.factoryName = "Electronics Factory";

        Machine solderingMachine = new Machine();
        solderingMachine.machineId = 105;
        solderingMachine.machineName = "Soldering Machine";
        solderingMachine.type = "Electronics";

        electronics.machine = solderingMachine;
        electronics.getFactoryDetails();


        // Factory 6
        Factory pharma = new Factory();
        pharma.factoryId = 6;
        pharma.factoryName = "Pharmaceutical Factory";

        Machine capsuleFiller = new Machine();
        capsuleFiller.machineId = 106;
        capsuleFiller.machineName = "Capsule Filler";
        capsuleFiller.type = "Medical";

        pharma.machine = capsuleFiller;
        pharma.getFactoryDetails();


        // Factory 7
        Factory chemicalPlant = new Factory();
        chemicalPlant.factoryId = 7;
        chemicalPlant.factoryName = "Chemical Plant";

        Machine reactorMachine = new Machine();
        reactorMachine.machineId = 107;
        reactorMachine.machineName = "Reactor Machine";
        reactorMachine.type = "Chemical";

        chemicalPlant.machine = reactorMachine;
        chemicalPlant.getFactoryDetails();


        // Factory 8
        Factory cementFactory = new Factory();
        cementFactory.factoryId = 8;
        cementFactory.factoryName = "Cement Factory";

        Machine crusherMachine = new Machine();
        crusherMachine.machineId = 108;
        crusherMachine.machineName = "Crusher Machine";
        crusherMachine.type = "Construction";

        cementFactory.machine = crusherMachine;
        cementFactory.getFactoryDetails();


        // Factory 9
        Factory paperMill = new Factory();
        paperMill.factoryId = 9;
        paperMill.factoryName = "Paper Mill";

        Machine pulpingMachine = new Machine();
        pulpingMachine.machineId = 109;
        pulpingMachine.machineName = "Pulping Machine";
        pulpingMachine.type = "Paper";

        paperMill.machine = pulpingMachine;
        paperMill.getFactoryDetails();


        // Factory 10
        Factory plasticFactory = new Factory();
        plasticFactory.factoryId = 10;
        plasticFactory.factoryName = "Plastic Factory";

        Machine moldingMachine = new Machine();
        moldingMachine.machineId = 110;
        moldingMachine.machineName = "Molding Machine";
        moldingMachine.type = "Plastic";

        plasticFactory.machine = moldingMachine;
        plasticFactory.getFactoryDetails();


        // Factory 11
        Factory glassFactory = new Factory();
        glassFactory.factoryId = 11;
        glassFactory.factoryName = "Glass Factory";

        Machine furnaceMachine = new Machine();
        furnaceMachine.machineId = 111;
        furnaceMachine.machineName = "Furnace Machine";
        furnaceMachine.type = "Glass";

        glassFactory.machine = furnaceMachine;
        glassFactory.getFactoryDetails();


        // Factory 12
        Factory bakery = new Factory();
        bakery.factoryId = 12;
        bakery.factoryName = "Bakery Factory";

        Machine doughKneader = new Machine();
        doughKneader.machineId = 112;
        doughKneader.machineName = "Dough Kneader";
        doughKneader.type = "Food";

        bakery.machine = doughKneader;
        bakery.getFactoryDetails();


        // Factory 13
        Factory beveragePlant = new Factory();
        beveragePlant.factoryId = 13;
        beveragePlant.factoryName = "Beverage Plant";

        Machine bottlingMachine = new Machine();
        bottlingMachine.machineId = 113;
        bottlingMachine.machineName = "Bottling Machine";
        bottlingMachine.type = "Liquid";

        beveragePlant.machine = bottlingMachine;
        beveragePlant.getFactoryDetails();


        // Factory 14
        Factory leatherFactory = new Factory();
        leatherFactory.factoryId = 14;
        leatherFactory.factoryName = "Leather Factory";

        Machine tanningMachine = new Machine();
        tanningMachine.machineId = 114;
        tanningMachine.machineName = "Tanning Machine";
        tanningMachine.type = "Leather";

        leatherFactory.machine = tanningMachine;
        leatherFactory.getFactoryDetails();


        // Factory 15
        Factory textileFactory = new Factory();
        textileFactory.factoryId = 15;
        textileFactory.factoryName = "Textile Factory";

        Machine dyeingMachine = new Machine();
        dyeingMachine.machineId = 115;
        dyeingMachine.machineName = "Dyeing Machine";
        dyeingMachine.type = "Textile";

        textileFactory.machine = dyeingMachine;
        textileFactory.getFactoryDetails();


        // Factory 16
        Factory steelPlant = new Factory();
        steelPlant.factoryId = 16;
        steelPlant.factoryName = "Steel Plant";

        Machine rollingMachine = new Machine();
        rollingMachine.machineId = 116;
        rollingMachine.machineName = "Rolling Machine";
        rollingMachine.type = "Metal";

        steelPlant.machine = rollingMachine;
        steelPlant.getFactoryDetails();


        // Factory 17
        Factory autoParts = new Factory();
        autoParts.factoryId = 17;
        autoParts.factoryName = "Auto Parts Factory";

        Machine assemblyMachine = new Machine();
        assemblyMachine.machineId = 117;
        assemblyMachine.machineName = "Assembly Machine";
        assemblyMachine.type = "Automobile";

        autoParts.machine = assemblyMachine;
        autoParts.getFactoryDetails();


        // Factory 18
        Factory toyFactory = new Factory();
        toyFactory.factoryId = 18;
        toyFactory.factoryName = "Toy Factory";

        Machine injectionMachine = new Machine();
        injectionMachine.machineId = 118;
        injectionMachine.machineName = "Injection Molding Machine";
        injectionMachine.type = "Plastic";

        toyFactory.machine = injectionMachine;
        toyFactory.getFactoryDetails();


        // Factory 19
        Factory electronicsFactory = new Factory();
        electronicsFactory.factoryId = 19;
        electronicsFactory.factoryName = "Electronics Factory";

        Machine pcbMachine = new Machine();
        pcbMachine.machineId = 119;
        pcbMachine.machineName = "PCB Assembling Machine";
        pcbMachine.type = "Electronics";

        electronicsFactory.machine = pcbMachine;
        electronicsFactory.getFactoryDetails();


        // Factory 20
        Factory furnitureFactory = new Factory();
        furnitureFactory.factoryId = 20;
        furnitureFactory.factoryName = "Furniture Factory";

        Machine cuttingMachine = new Machine();
        cuttingMachine.machineId = 120;
        cuttingMachine.machineName = "Cutting Machine";
        cuttingMachine.type = "Wood";

        furnitureFactory.machine = cuttingMachine;
        furnitureFactory.getFactoryDetails();

    }
}