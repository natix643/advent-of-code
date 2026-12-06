package aoc.year2026.day05

const val example = "[9] [*9] [/2] [1->9] [oct] [bksp]"

interface Button {
    operator fun invoke(input: Int): Int
}

class Append(val arg: Int) : Button {
    override fun invoke(input: Int) =
        if (input == 0) arg
        else (input.toString() + arg).toInt()

    override fun toString() = "[$arg]"

    companion object {
        val REGEX = Regex("""(\d)""")
    }
}

class Mul(val arg: Int) : Button {
    override fun invoke(input: Int) = input * arg
    override fun toString() = "[*$arg]"

    companion object {
        val REGEX = Regex("""\*(\d)""")
    }
}

class Div(val arg: Int) : Button {
    override fun invoke(input: Int) = input / arg
    override fun toString() = "[/$arg]"

    companion object {
        val REGEX = Regex("""/(\d)""")
    }
}

class Replace(val from: Int, val to: Int) : Button {
    override fun invoke(input: Int) = input.toString()
        .replace(from.digitToChar(), to.digitToChar())
        .toInt()

    override fun toString() = "[$from->$to]"

    companion object {
        val REGEX = Regex("""(\d)->(\d)""")
    }
}

class Oct : Button {
    override fun invoke(input: Int) = input.toString(8).toInt()
    override fun toString() = "[oct]"
}

class Bksp : Button {
    override fun invoke(input: Int) = input.toString().let {
        if (it.length == 1) 0
        else it.dropLast(1).toInt()
    }

    override fun toString() = "[bksp]"
}

fun parseButtons(input: String): List<Button> {
    return input.split(' ').map { part ->
        parseButton(part.drop(1).dropLast(1))
    }
}

fun parseButton(string: String): Button {
    return when {
        string == "oct" -> Oct()

        string == "bksp" -> Bksp()

        Append.REGEX.matches(string) -> {
            val (arg) = Append.REGEX.matchEntire(string)!!.destructured
            Append(arg.toInt())
        }

        Mul.REGEX.matches(string) -> {
            val (arg) = Mul.REGEX.matchEntire(string)!!.destructured
            Mul(arg.toInt())
        }

        Div.REGEX.matches(string) -> {
            val (arg) = Div.REGEX.matchEntire(string)!!.destructured
            Div(arg.toInt())
        }

        Replace.REGEX.matches(string) -> {
            val (from, to) = Replace.REGEX.matchEntire(string)!!.destructured
            Replace(from.toInt(), to.toInt())
        }

        else -> throw IllegalArgumentException(string)
    }
}
