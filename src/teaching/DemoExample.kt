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
    println("Result ${demo.checkPang("thequickbrownfoxjumpsoverthelazydog")}")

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
    fun checkPang(sentence: String): Boolean{
         val booleanArray = BooleanArray(26)
         for (char in sentence.chars()){
             if (!(booleanArray[char - 'a'.code])){
                 booleanArray[char - 'a'.code] = true
             }
         }
         return booleanArray.size == 26
    }
}
//bit manipulation













