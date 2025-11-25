fun main(){
    println("Задание какое запустить? \n 1 перевод, 2 лайки, 3 сервис музыки?")
    val a = readln()
    if(a == "1") zad1()
    else if(a == "2") zad2()
    else if(a == "3") zad3()

}
fun zad1() {
    //1 задание
    println("Напишите сумму перевода: ")
    // Колво денег пользователя
    val amount :Double = readln().toDouble()
    //минимум перевода 35 рубля или ошибка
    if(amount >= 35) {
        val comis = amount * 0.0075
        println("Переведено: ${amount-comis}, коммисия: $comis")
    } else {
        println("Ошибка")
    }
}
//2 задание
fun zad2() {
    println("Напишите кол-во лайков: ")
    val Likes : Int = readln().toInt()
    //конец строки вывода какое слово будет
    var Stroka2:String = ""
    if(Likes == 1 || Likes% 10 == 1 && Likes != 11) Stroka2 = "человеку"
    else if(Likes == 11 || Likes % 10 == 2 || Likes % 10 == 3 || Likes % 10 == 4) Stroka2="людям"
    else Stroka2="людям"
    //дополняем конец словом
    val Stroka = "Понравилось $Likes $Stroka2"
    println(Stroka)
}
//3 задание
fun zad3(){
    println("Вы постоянный пользователь сервиса? Выберите цифру \n 1) Да \n 2) Нет")
    val otvet = readln()
    //постоянный пользователь или нет True или False
    var UserPos : Boolean = false
    //Итог после скидок
    var Itog :Double = 0.0
    if(otvet == "1")  UserPos = true
    //если не постоянный то уже по дефолту False
    println("Введите сумму покупки: ")
    val otvet2 :Double = readln().toDouble()
    if(otvet2 > 1000 && otvet2 < 10000) {
        //скидка 100 рублей
        Itog = otvet2 - 100
    }
    //скидка 5%
    else if(otvet2 > 10000) Itog = otvet2-(otvet2*0.05)
    else Itog = otvet2
    //скидка постоянным пользователям 1%
    if(UserPos) Itog -= Itog*0.01
    println("Итоговая сумма: $Itog")
}