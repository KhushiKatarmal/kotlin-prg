interface I1
{
    val name: String

    fun start()

    fun stop()
    {
        println("This is Interface")
    }
}

class C1 : I1 {
    override val name: String = "Calling Interface"

    override fun start() {
        println("Start Interface")
    }
}

fun main()
{
    val obj = C1()
    obj.start()
    obj.stop()
}
