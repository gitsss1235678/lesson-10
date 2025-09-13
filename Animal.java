//this activity is mainly to explain multi-level inheritence
//parent class
class Animal{
        void eat(){
                System.out.println("eating...Animal class...eat method");
        }
}
class Lion extends Animal{
        void roar(){
                System.out.println("Roar...Lion class...roar method");
        }
}