enum class colortype(val code:String, val id:Int,val translate:String) {
    red("#FF0000",1,"Красный"),
    blue("#00FF00",2,"Синий"),
    green("#0000FF",3,"Зелёный"),
    white("#FFFFFF",4,"Белый"),
    black("#000000",5,"Чёрный");

    fun colorinfo(){
        println("Цвет: $translate, Код: $code, ID: $id")
    }

    fun getwhite(){
        if(name=="${red}"){
            println("Смешайте Синий и Зеленый с Красным цветом чтоб получить белый")
        }
        else if(name=="${blue}"){
            println("Смешайте Зелёный и Красный с Синим цветом чтоб получить белый")
        }else if(name=="${green}"){
            println("Смешайте Синий и Красный с Зелёным цветом чтоб получить белый")
        }else if(name=="${black}"){
            println("Из черного нельзя получить белый")
        }else if(name=="${white}"){
            println("Это итак белый цвет")
        }


    }

    fun codecolor(){
        println("Код цвета: $code")
    }

}