open class C1
{
    open fun add(a: Int, b: Int)
    {
        println(a + b)
    }
}

class C2 : C1()
{
    override fun add(a: Int, b: Int)
    {
        println(100 + b)
    }
}

fun main()
{
    val obj = C2()
    obj.add(15, 25)
}
