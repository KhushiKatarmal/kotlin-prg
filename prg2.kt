open class C1
{
    fun add()
    {
        val sum = 15 + 25
        println("Sum is " + sum)
    }
}

class C2 : C1()
{
    fun add1()
    {
        super.add()
        println("Addition Done")
    }
}

fun main()
{
    val classObj = C2()

    classObj.add1()
}
