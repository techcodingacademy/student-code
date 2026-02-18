package teaching

import java.util.Arrays


fun main(){
   val demo = DemoExample()
    val attendance = arrayOf(1, 0, 1, 0, 0, 1, 1, 0)
//    demo.calculateEvenOrOdd(2026)
//    println(5 xor 3)
//    val result = demo.absentees(intArrayOf(1, 0, 1, 0))
//    println("What is output ${result}")
//    println("Number of student absentees ${demo.maxConsecutiveAbs(attendance)}")
    //demo.patternBase(5)
   // demo.trianglePatter(5)
//    demo.rightAngled(5)
//    demo.invertedTriangle(5)
//    demo.checkProved(10)
//    demo.iterationLogic()
//    demo.skipTargetNum()
//    demo.peramind(9)
   // demo.squareWithMiddle(5)
    //println(demo.acceptValue())
    //println("Check if index passed in is found:${demo.findAndElement(attendance,3)}")
   // demo.createMatrix()
    //demo.squareMatrix()
//    println(demo.checkAlternatingBits(10))
//    val array = BooleanArray(26)
//    println("Boolean Array ${array.toMutableList()}")
   // println("Result ${demo.checkPang("thequickbrownfoxjumpsoverthelazydog")}")

    println(demo.findInterger(intArrayOf(5,7,11,13,21),5))
    demo.bitWiseOr(1,5)
    //demo.checkEvenOrOdd(17)
    demo.checkEvenOrOdd(12)
    println("GCD OF num ${demo.findGcdOfNum(12,18)}")
    println("Value of xor ${ demo.check(-1)}")
}
class DemoExample {

    fun calculateEvenOrOdd(n: Int){
        if ((n and 1) == 0){
            println("Even")
        }else{
          println("Odd")
        }
    }

    fun absentees(attendance: IntArray): Int {
        var count = 0
        val absentees = BooleanArray(attendance.size)//{f,f,f,f}
        for (i in attendance.indices){
            if (attendance[i] == 0){
                count++
                // once attendance is 0 meaning it absentees but 1 is present
                absentees[i] = true
            }
        }
       return count
    }
    //val attendance = intArrayOf(1, 0, 1, 0, 0, 1)
    fun attendanceCheck(attendance: IntArray): Int{
       var absentees = 0
        val allAttendance = BooleanArray(attendance.size)
        for (i in attendance.indices){
            if (attendance[i] == 0){
                allAttendance[i] = true
                absentees++
            }
        }
        return absentees
    }
    //val attendance = intArrayOf(1, 0, 1, 0, 0, 1, 1, 0)
    fun maxConsecutiveAbs(attendance: IntArray): Int {
       var currentCount = 0
        var maxCount = 0

       for (i in attendance.indices){
           if (attendance [i] == 0){
               currentCount++
               maxCount = maxOf(maxCount,currentCount)
           }else{
               currentCount = 0
           }
       }
       return maxCount
    }
    fun patternBase(n: Int){

        for (i in 0 until n){

            for ( j in 0 until n-i){
                print("${j+1} ")
            }
           println("")
        }
    }
    fun trianglePatter(n: Int) {

        for (i in 0 until n) {
            for (space in 0 until n - i - 1) {
                print(" ")
            }

            for (j in 0 until 2 * (i + 1)) {
                print(" ${j + 1}")
            }

            println(" ")
        }
    }
    fun rightAngled(n: Int){

        for (i in 0 until n){
            for (star in 0 until i + 1){
                print("* ")
            }
            println("")
        }

    }
    fun invertedTriangle(n:Int){
        for (i in 0 until n){
            for (star in 0 until n-i){
                print("* ")
            }
            println("")
        }
        println("==============")
    }
    fun checkProved(score: Int){
        if (score > 80)
            println("It greater then")
            println("Not")
    }
    fun iterationLogic(){
        val string = "Ajagunna Abiodun".iterator()
        while (string.hasNext()){
            val update = string.next()
            println("New update that was printed: $update")
        }
    }
    fun skipTargetNum(){
        val numberToSkip = 5
        val range = (1..10)
        for (i in range){
            if (i != numberToSkip)
                println("range printed $i")
        }
    }
//    fun peramind(n: Int){
//        for (i in 0 until 2 * n){
//
//
//        }
//    }
    fun squareWithMiddle(n:Int){

        for (i in 0 until n){
            for (j in 0 until n){
                if (i == 0 || i == n-1 || j == 0 || j == n-1){
                    print("* ")
                }else {
                    print("  ")
                }
            }
            println("")
        }

    }
    fun acceptValue(){
        println("Enter a number")
        val acceptedValue = readln().toInt()

        val newArray: MutableList<Int> = mutableListOf()
        for (i in 0 until newArray.size){
            newArray.add(acceptedValue)
            println(newArray[i])
        }
    }

    fun findAndElement(arr1: Array<Int>,index: Int): Int{
       return arr1[0] + arr1.size * arr1[index]
    }
    fun createMatrix(){
       val newList: MutableList<MutableList<Int>> = arrayListOf()// {{}}
        println(newList)
        println("Enter your numbers: ")
        for (i in 0 until 2){
            val rows: MutableList<Int> = arrayListOf()
            for (i in 0 until 3){
                val newNumbers = readln().toInt()
                rows.add(newNumbers)
            }
            newList.add(rows)

        }
        println(newList)
    }
    fun squareMatrix(){
        println("Enter a numbers: ")
        val squareMat: MutableList<MutableList<Int>> = mutableListOf() // {}
        for (i in 0 until 3){
            val rowMat: MutableList<Int> = mutableListOf()
            for (i in 0 until 3){
                val scanner = readln().toInt()
                rowMat.add(scanner)
            }
            squareMat.add(rowMat)
        }
        println(squareMat)
    }
    fun checkAlternatingBits(input: Int): Boolean {
        val num = input xor (input shr 1)
        return (num and (num + 1)) == 0
    }

    fun findDiagonalOrder(mat: Array<IntArray>): IntArray {
        val newIntArray:IntArray = intArrayOf()
        var count = 0
        for (i in 0 until mat.size){
            for (j in 0 until mat.size){

                if (i == j || i + j == mat.size -2 || i+ j == mat.size -1 ){
                    count ++
                    newIntArray[count] = mat[i][j]
                }
            }
        }
        return newIntArray
    }
//    fun checkPang(sentence: String): Boolean{
//         val storeBoolean = BooleanArray(26)
//         var counter = 0
//         for (ch in  sentence.indices){
//             if (!storeBoolean[ch - 'a'.code]){
//                 storeBoolean[ch - 'a'.code] = true
//                 counter ++
//             }
//         }
//         return counter == 26
//    }
    fun findGcd(a: Int, b: Int): Int {
        return if (b == 0) {
            a
        } else {
            findGcd(b, a % b)
        }
    }

    //5,7,11,13,21 .,5
    fun findInterger(arr1: IntArray,k: Int): Int{
       // val newArray = IntArray(arr1.size){0}
        var counter = 0
        for (i in arr1.indices){
            if (arr1[i] > k){
                counter ++
            }
        }
        return counter
    }

    fun bitWiseOr(num1: Int,num2: Int){
        println("BitWise demo ${num1 shl num2}")
    }
    fun checkEvenOrOdd(num: Int){
        if (num and 1 == 0){
            println("It is even $num")
        }else{
            println("It odd num $num")
        }

    }
    fun findGcdOfNum(number1: Int,number2: Int): Int{
        var gcd = 1
        for (i in 2 until minOf(number1,number2)){
           if (number1 % i == 0 && number2%i == 0){
               gcd = i
           }
        }
        return gcd
    }
//    fun findNumbers(nums: IntArray): Int {
//
//        val isEvenDigits = booleanArrayOf(false, false, true, false, true, false, true, false, true, false, true)
//        var count = 0
//        for (num in nums) {
//            val digits = if (num == 0) 1 else (log10(num.toDouble()).toInt() + 1)
//            if (isEvenDigits[digits]) {
//                count++
//            }
//        }
//        return count
//    }

    fun sortedSquares(nums: IntArray): IntArray {
        val n = nums.size
        val result = IntArray(n)
        var left = 0
        var right = n - 1
        var position = n - 1

        while (left <= right) {
            var left = nums[left] * nums[left]
            var right = nums[right] * nums[right]

            if (left > right) {
                result[position] = left
                left++
            } else {
                result[position] = right
                right--
            }
            position--
        }

        return result
    }
    fun check(number: Int): Int{
        var xr = 0
        for (i in 1..number){

            xr = xr xor i
        }
        return xr
    }

}
//bit manipulation













