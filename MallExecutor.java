class MallExecutor {

public static void main(String[] args) {

// Orion Mall
Mall orionMall = new Mall();
orionMall.mallId = 1;
orionMall.mallName = "Orion Mall";

Shop relianceStore = new Shop();
relianceStore.shopId = 101;
relianceStore.shopName = "Reliance Trends";

orionMall.shop = relianceStore;
orionMall.getMallDetails();


// Forum Mall
Mall forumMall = new Mall();
forumMall.mallId = 2;
forumMall.mallName = "Forum Mall";

Shop nikeStore = new Shop();
nikeStore.shopId = 102;
nikeStore.shopName = "Nike Store";

forumMall.shop = nikeStore;
forumMall.getMallDetails();


// Garuda Mall
Mall garudaMall = new Mall();
garudaMall.mallId = 3;
garudaMall.mallName = "Garuda Mall";

Shop adidasStore = new Shop();
adidasStore.shopId = 103;
adidasStore.shopName = "Adidas Store";

garudaMall.shop = adidasStore;
garudaMall.getMallDetails();


// GT World Mall
Mall gtWorldMall = new Mall();
gtWorldMall.mallId = 4;
gtWorldMall.mallName = "GT World Mall";

Shop pumaStore = new Shop();
pumaStore.shopId = 104;
pumaStore.shopName = "Puma Store";

gtWorldMall.shop = pumaStore;
gtWorldMall.getMallDetails();


// Mantri Mall
Mall mantriMall = new Mall();
mantriMall.mallId = 5;
mantriMall.mallName = "Mantri Square";

Shop lifestyleStore = new Shop();
lifestyleStore.shopId = 105;
lifestyleStore.shopName = "Lifestyle";

mantriMall.shop = lifestyleStore;
mantriMall.getMallDetails();


// UB City Mall
Mall ubCityMall = new Mall();
ubCityMall.mallId = 6;
ubCityMall.mallName = "UB City";

Shop zaraStore = new Shop();
zaraStore.shopId = 106;
zaraStore.shopName = "Zara";

ubCityMall.shop = zaraStore;
ubCityMall.getMallDetails();


// Phoenix Mall
Mall phoenixMall = new Mall();
phoenixMall.mallId = 7;
phoenixMall.mallName = "Phoenix Marketcity";

Shop hnmStore = new Shop();
hnmStore.shopId = 107;
hnmStore.shopName = "H&M";

phoenixMall.shop = hnmStore;
phoenixMall.getMallDetails();


// Central Mall
Mall centralMall = new Mall();
centralMall.mallId = 8;
centralMall.mallName = "Central Mall";

Shop pantaloonsStore = new Shop();
pantaloonsStore.shopId = 108;
pantaloonsStore.shopName = "Pantaloons";

centralMall.shop = pantaloonsStore;
centralMall.getMallDetails();


// Esteem Mall
Mall esteemMall = new Mall();
esteemMall.mallId = 9;
esteemMall.mallName = "Esteem Mall";

Shop relianceDigital = new Shop();
relianceDigital.shopId = 109;
relianceDigital.shopName = "Reliance Digital";

esteemMall.shop = relianceDigital;
esteemMall.getMallDetails();


// Vega City Mall
Mall vegaCityMall = new Mall();
vegaCityMall.mallId = 10;
vegaCityMall.mallName = "Vega City Mall";

Shop maxStore = new Shop();
maxStore.shopId = 110;
maxStore.shopName = "Max Fashion";

vegaCityMall.shop = maxStore;
vegaCityMall.getMallDetails();


// Lulu Mall
Mall luluMall = new Mall();
luluMall.mallId = 11;
luluMall.mallName = "Lulu Mall";

Shop appleStore = new Shop();
appleStore.shopId = 111;
appleStore.shopName = "Apple Store";

luluMall.shop = appleStore;
luluMall.getMallDetails();


// Inorbit Mall
Mall inorbitMall = new Mall();
inorbitMall.mallId = 12;
inorbitMall.mallName = "Inorbit Mall";

Shop woodlandStore = new Shop();
woodlandStore.shopId = 112;
woodlandStore.shopName = "Woodland";

inorbitMall.shop = woodlandStore;
inorbitMall.getMallDetails();


// Brookefield Mall
Mall brookefieldMall = new Mall();
brookefieldMall.mallId = 13;
brookefieldMall.mallName = "Brookefield Mall";

Shop samsungStore = new Shop();
samsungStore.shopId = 113;
samsungStore.shopName = "Samsung Store";

brookefieldMall.shop = samsungStore;
brookefieldMall.getMallDetails();


// City Center Mall
Mall cityCenterMall = new Mall();
cityCenterMall.mallId = 14;
cityCenterMall.mallName = "City Center Mall";

Shop leviStore = new Shop();
leviStore.shopId = 114;
leviStore.shopName = "Levi's";

cityCenterMall.shop = leviStore;
cityCenterMall.getMallDetails();


// Gopalan Mall
Mall gopalanMall = new Mall();
gopalanMall.mallId = 15;
gopalanMall.mallName = "Gopalan Mall";

Shop bataStore = new Shop();
bataStore.shopId = 115;
bataStore.shopName = "Bata";

gopalanMall.shop = bataStore;
gopalanMall.getMallDetails();


// Elements Mall
Mall elementsMall = new Mall();
elementsMall.mallId = 16;
elementsMall.mallName = "Elements Mall";

Shop titanStore = new Shop();
titanStore.shopId = 116;
titanStore.shopName = "Titan";

elementsMall.shop = titanStore;
elementsMall.getMallDetails();


// Sigma Mall
Mall sigmaMall = new Mall();
sigmaMall.mallId = 17;
sigmaMall.mallName = "Sigma Mall";

Shop raymondStore = new Shop();
raymondStore.shopId = 117;
raymondStore.shopName = "Raymond";

sigmaMall.shop = raymondStore;
sigmaMall.getMallDetails();


// Total Mall
Mall totalMall = new Mall();
totalMall.mallId = 18;
totalMall.mallName = "Total Mall";

Shop jockeyStore = new Shop();
jockeyStore.shopId = 118;
jockeyStore.shopName = "Jockey";

totalMall.shop = jockeyStore;
totalMall.getMallDetails();


// Prestige Mall
Mall prestigeMall = new Mall();
prestigeMall.mallId = 19;
prestigeMall.mallName = "Prestige Mall";

Shop crocsStore = new Shop();
crocsStore.shopId = 119;
crocsStore.shopName = "Crocs";

prestigeMall.shop = crocsStore;
prestigeMall.getMallDetails();


// Brigade Mall
Mall brigadeMall = new Mall();
brigadeMall.mallId = 20;
brigadeMall.mallName = "Brigade Mall";

Shop fossilStore = new Shop();
fossilStore.shopId = 120;
fossilStore.shopName = "Fossil";

brigadeMall.shop = fossilStore;
brigadeMall.getMallDetails();

}
}