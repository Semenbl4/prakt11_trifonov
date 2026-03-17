enum class statuses(val step:Int,val translate:String) {
    ozhid(1,"Ожидание"),
    gotovit(2,"Готовиться"),
    dostav(3,"Доставляеться"),
    zav(4,"Завершен");

    fun info(){
        println("Статус: $translate, шаг:$step")
    }

    fun endofzakaz(){
        val konzakaz=zav.step-this.step
        if(konzakaz==0){
            println("Ваш заказ уже завершён")
        }
        else{
            println("Ваш заказ будет через ${konzakaz*5} минут")
        }

    }

    fun statuzak(){
        println("Статус вашего заказа ${this.translate}")
    }
}