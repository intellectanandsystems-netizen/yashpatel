fun main(){
println("Enter Name")
    var nm: String? = readln()
println("Enter a roll number")
    var rollno: Int = Integer.valueOf(readln())
println("Enter a course")
    var course: String? = readln()
println("Enter your percentage")
    var percentage: Int = Integer.valueOf(readln())

 println("Student Name : $nm")
    println("Roll Number  : $rollno")
    println("Course       : $course")
    println("Percentage   : $percentage%")

if (percentage >= 40) {
        println("Result       : PASS")
    } else {
        println("Result       : FAIL")
    }

}