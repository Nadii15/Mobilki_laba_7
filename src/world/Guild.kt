package world

fun main(){
    val quest = Quest("Поиск артифакта",3 ,800,"Средний")
    val contract = Contract("Защита каравана","Гильдия купцов","Охрана груза",1200)
    val specialOp = SpecialOperation("Операция 'Тень' ", 2500,2,true)

    println ("Информация о квесте: ")
    println("Название: ${quest.title},Награда:${quest.reward}")

    println("\nИнформация о контракте: ")
    println("Название: ${contract.title}, Заказчи: ${contract.clientName}")

    println("\nИнформация о спецоперации: ")
    println("Название: ${specialOp.title}")
    specialOp.showReward()
}