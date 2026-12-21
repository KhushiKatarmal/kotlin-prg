open class C1(var name: String)
{
    fun start()
    {
        println("Name is $name")
    }
}

class C2(var name1: String) : C1(name1)
{
    fun run()
    {
        println("Running $name1")
    }
}

fun main()
{
    val c = C2("James")
    c.run()
    c.start()
}
