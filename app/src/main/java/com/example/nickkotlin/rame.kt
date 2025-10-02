package com.example.nickkotlin

fun main(){
    val p1 = Person("giorgi", 1)
    p1.name = "nika"
    p1.study(p1.id)



    val s1 = Student("saba", 2, 20,3.45)
    s1.study(s1.id)
}
open class Person(var name:String, protected var id:Int):Rame{
//    val name = ""
//    val id = 0

    open fun study(a:Int):Boolean{
        return false
    }
}

class Student(name:String, id:Int, val age:Int, val gpa:Double):Person(name, id){
//    val age = 0
    override fun study(a: Int): Boolean {
        if (id == 1){id++}
        return true
    }

}


interface Rame{
    fun plays()
    fun reads():String
}