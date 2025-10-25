package world

class SpecialOperation(
    title:String,
    reward:Int,
    val requiredClearance: Int,
    val isCovert: Boolean ) : Mission(title,reward)
{
    fun showReward(){
        println("Требуется допус: $requiredClearance")
        println("Режим скорости: ${if (isCovert) "Совершенно секретно" else "Обычный" }")
    }
}

