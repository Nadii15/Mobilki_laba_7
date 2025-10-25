package world

class Quest(
    title:String,
    val duration: Int,
    reward:Int,
    val difficulty:String
):Mission(title,reward)
{

}