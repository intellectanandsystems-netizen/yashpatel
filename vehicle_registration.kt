
class VehicleService(
    var vehicleId: Int = 0,
    var ownerName: String = "",
    var vehicleNumber: String = "",
    var vehicleType: String = "",
    var serviceType: String = "",
    var serviceCharge: Double = 0.0,
    var serviceStatus: String = ""
) {
    fun input() {
        print("Enter Vehicle ID: ")
        vehicleId = readln().toInt()

        print("Enter Owner Name: ")
        ownerName = readln()

        print("Enter Vehicle Number: ")
        vehicleNumber = readln()

        print("Enter Vehicle Type: ")
        vehicleType = readln()

        print("Enter Service Type: ")
        serviceType = readln()

        print("Enter Service Charge: ")
        serviceCharge = readln().toDouble()

        print("Enter Service Status: ")
        serviceStatus = readln()
    }

    fun show() {
        println("Vehicle ID: $vehicleId")
        println("Owner Name: $ownerName")
        println("Vehicle Number: $vehicleNumber")
        println("Vehicle Type: $vehicleType")
        println("Service Type: $serviceType")
        println("Service Charge: $serviceCharge")
        println("Service Status: $serviceStatus")
        println("-----------------------------")
    }
}

fun main() {
    val services = mutableListOf<VehicleService>()

    var choice: Int

    do {
        println("\n===== VEHICLE SERVICE MANAGEMENT =====")
        println("1. Add Service")
        println("2. Display Service")
        println("3. Search Service")
        println("4. Update Service")
        println("5. Delete Service")
        println("6. Exit")

        print("Enter Choice: ")
        choice = readln().toInt()

        when (choice) {
            1 -> {
                val v = VehicleService()
                v.input()

                services.add(v)

                println("Service Added Successfully!")
            }

            2 -> {
                if (services.isEmpty()) {
                    println("No Services Found")
                } else {
                    for (v in services) {
                        v.show()
                    }
                }
            }

            3 -> {
                print("Enter Vehicle ID: ")
                val id = readln().toInt()

                val v = services.find { it.vehicleId == id }

                if (v != null) {
                    v.show()
                } else {
                    println("Service Not Found")
                }
            }

            4 -> {
                print("Enter Vehicle ID to Update: ")
                val id = readln().toInt()

                val v = services.find { it.vehicleId == id }

                if (v != null) {
                    println("Enter New Vehicle Details:")
                    v.input()

                    println("Service Updated Successfully!")
                } else {
                    println("Service Not Found")
                }
            }

            5 -> {
                print("Enter Vehicle ID to Delete: ")
                val id = readln().toInt()

                val result = services.removeIf {
                    it.vehicleId == id
                }

                if (result) {
                    println("Service Deleted Successfully!")
                } else {
                    println("Service Not Found")
                }
            }

            6 -> println("Application Closed")

            else -> println("Invalid Choice")
        }

    } while (choice != 6)
}
