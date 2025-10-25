package pets

open class Pet(val speed: Int ,
               val maxHandle: Int ,
               val name: String
) {
    fun describe(){
        println("Питомец:$name,Здоровье: $maxHandle,Скорость:$speed ")
    }
    fun makeSound(){
        println("$name Подаёт голос.")
    }
}