package characters

class Enemy(
    name:String,
    hp:Int = 0,
    element:String = "Нейтральный"
) : GameCharacter(name,hp,element) {
}