import nedelya as nedelya

enum class nedelya(val number: Int,val translate:String) {
    pon(1,"Понедельник"),
    vtor(2,"Вторник"),
    sr(3,"Среда"),
    chet(4,"Четверг"),
    pyat(5,"Пятница"),
    sub(6,"Суббота"),
    vos(7,"Воскресенье");

    fun opisanie(){
        println("День №$number, $translate")
    }

    fun vihod(){
        if(number==6 || number==7){
            println("Это выходной день $translate")
        }
        else{
            println("Этот день не является выходным, $translate")
        }
    }

    fun endofweek(){
        val konweek=vos.number-this.number
        if(konweek==1){
            println("До конца недели осталcя $konweek день")
        }
        else if(konweek==2 ||konweek==3 || konweek==4){
            println("До конца недели осталось $konweek дня")
        }else{
            println("До конца недели осталось $konweek дней")
        }

    }
}





