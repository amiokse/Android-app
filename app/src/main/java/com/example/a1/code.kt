import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

open class SmartDevice(val name: String, val category: String) {

    var deviceStatus = "online"
        protected set

    open val deviceType = "unknown"

    open fun turnOn() {
        deviceStatus = "on"
    }

    open fun turnOff() {
        deviceStatus = "off"
    }

    fun printDeviceInfo(){
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

class SmartTvDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart TV"

    private var speakerVolume by RangeRegulator(initialValue = 1, minValue = 0, maxValue = 100)

    private var channelNumber by RangeRegulator(initialValue = 5, minValue = 0, maxValue = 200)

    fun increaseSpeakerVolume() {
        speakerVolume++
        println("Volume increased to $speakerVolume.")
    }

    fun nextChannel() {
        channelNumber++
        println("Channel number increased to $channelNumber.")
    }

    override fun turnOn() {
        super.turnOn()
        println(
            "$name is turned on. Speaker volume is set to $speakerVolume and channel number is " +
                    "set to $channelNumber."
        )
    }

    override fun turnOff() {
        super.turnOff()
        println("$name turned off")
    }

    fun decreaseVolume(){
        speakerVolume--
        println("Volume number decreased to $speakerVolume.")
    }
    fun previousChannel(){
        println("Channel number previous to ${channelNumber-1}.")
    }
}

class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart Light"

    private var brightnessLevel by RangeRegulator(initialValue = 0, minValue = 0, maxValue = 100)

    fun increaseBrightness() {
        brightnessLevel++
        println("Brightness increased to $brightnessLevel.")
    }

    override fun turnOn() {
        super.turnOn()
        brightnessLevel = 2
        println("$name turned on. The brightness level is $brightnessLevel.")
    }

    override fun turnOff() {
        super.turnOff()
        brightnessLevel = 0
        println("Smart Light turned off")
    }
    fun decreaseBrightness(){
        brightnessLevel--
        println("Brightness decreased to $brightnessLevel.")
    }
}

class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {

    var deviceTurnOnCount = 0
        private set

    fun turnOnTv() {
        if(smartTvDevice.deviceStatus != "on"){
            deviceTurnOnCount++
            smartTvDevice.turnOn()
        }
    }

    fun turnOffTv() {
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            deviceTurnOnCount--
            smartTvDevice.turnOff()
        }
    }

    fun increaseTvVolume() {
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartTvDevice.increaseSpeakerVolume()
        }
    }

    fun changeTvChannelToNext() {
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartTvDevice.nextChannel()
        }
    }

    fun turnOnLight() {
        if(smartLightDevice.deviceStatus != "on"){
            deviceTurnOnCount++
            smartLightDevice.turnOn()
        }
    }

    fun turnOffLight() {
        if(smartLightDevice.deviceStatus != "on"){
            println("smartLightDevice is OFF!")
        } else{
            deviceTurnOnCount--
            smartLightDevice.turnOff()
        }
    }

    fun increaseLightBrightness() {
        if(smartLightDevice.deviceStatus != "on"){
            println("smartLightDevice is OFF!")
        } else{
            smartLightDevice.increaseBrightness()
        }
    }

    fun turnOffAllDevices() {
        turnOffTv()
        turnOffLight()
    }

    fun decreaseTvVolume(){
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartTvDevice.decreaseVolume()
        }
    }

    fun previousSmartTvChannel(){
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartTvDevice.previousChannel()
        }
    }

    fun printSmartTvInfo(){
        if(smartTvDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartTvDevice.printDeviceInfo()
        }
    }

    fun printSmartLightInfo(){
        if(smartLightDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartLightDevice.printDeviceInfo()
        }
    }

    fun decreaseLightBrightness(){
        if(smartLightDevice.deviceStatus != "on"){
            println("smartTvDevice is OFF!")
        } else{
            smartLightDevice.decreaseBrightness()
        }
    }
}

class RangeRegulator(
    initialValue: Int,
    private val minValue: Int,
    private val maxValue: Int
) : ReadWriteProperty<Any?, Int> {

    var fieldData = initialValue

    override fun getValue(thisRef: Any?, property: KProperty<*>): Int {
        return fieldData
    }

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Int) {
        if (value in minValue..maxValue) {
            fieldData = value
        }
    }
}

fun main() {
    val smartHome = SmartHome(
        SmartTvDevice("Android TV", "Entertainment"),
        SmartLightDevice("Google Light", "Utility")
    )

    smartHome.turnOnTv()
    smartHome.turnOffTv()
    smartHome.turnOnTv()
    smartHome.increaseTvVolume()
    smartHome.increaseTvVolume()
    smartHome.increaseTvVolume()
    smartHome.increaseTvVolume()
    smartHome.changeTvChannelToNext()
    smartHome.decreaseTvVolume()
    smartHome.previousSmartTvChannel()
    smartHome.printSmartTvInfo()

    println("______________________________________________")
    smartHome.turnOnLight()
    smartHome.turnOffLight()
    smartHome.turnOnLight()
    smartHome.increaseLightBrightness()
    smartHome.printSmartLightInfo()
    smartHome.decreaseLightBrightness()
    smartHome.turnOffAllDevices()


}