abstract class C1
{
    abstract fun display()

    fun show()
    {
        println("Hello")
    }
}

class C2 : C1()
{
    override fun display() {
        println("This is Kotlin")
    }
}

fun main()
{
    val obj = C2()
    obj.show()
    obj.display()
}
