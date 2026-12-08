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

    // 11.1: Метод для вывода информации об устройстве
    open fun printDeviceInfo() {
        println("Device name: $name, category: $category, type: $deviceType")
    }
}

class SmartTvDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart TV"

    private var speakerVolume by RangeRegulator(initialValue = 2, minValue = 0, maxValue = 100)
    private var channelNumber by RangeRegulator(initialValue = 1, minValue = 0, maxValue = 200)

    fun increaseSpeakerVolume() {
        speakerVolume++
        println("Speaker volume increased to $speakerVolume.")
    }

    // 11.2: Уменьшение громкости
    fun decreaseSpeakerVolume() {
        speakerVolume--
        println("Speaker volume decreased to $speakerVolume.")
    }

    fun nextChannel() {
        channelNumber++
        println("Channel number increased to $channelNumber.")
    }

    // 11.2: Предыдущий канал
    fun previousChannel() {
        channelNumber--
        println("Channel number decreased to $channelNumber.")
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
}

class SmartLightDevice(deviceName: String, deviceCategory: String) :
    SmartDevice(name = deviceName, category = deviceCategory) {

    override val deviceType = "Smart Light"

    private var brightnessLevel by RangeRegulator(initialValue = 0, minValue = 0, maxValue = 100)

    fun increaseBrightness() {
        brightnessLevel++
        println("Brightness increased to $brightnessLevel.")
    }

    // 11.3: Уменьшение яркости
    fun decreaseBrightness() {
        brightnessLevel--
        println("Brightness decreased to $brightnessLevel.")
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
}

class SmartHome(
    val smartTvDevice: SmartTvDevice,
    val smartLightDevice: SmartLightDevice
) {

    var deviceTurnOnCount = 0
        private set

    // 11.4: Проверка, что устройство включено (deviceStatus == "on")
    fun turnOnTv() {
        deviceTurnOnCount++
        smartTvDevice.turnOn()
    }

    fun turnOffTv() {
        deviceTurnOnCount--
        smartTvDevice.turnOff()
    }

    fun increaseTvVolume() {
        if (smartTvDevice.deviceStatus == "on") smartTvDevice.increaseSpeakerVolume()
        else println("TV is off. Turn it on first.")
    }

    // 11.5: Метод для уменьшения громкости
    fun decreaseTvVolume() {
        if (smartTvDevice.deviceStatus == "on") smartTvDevice.decreaseSpeakerVolume()
        else println("TV is off. Turn it on first.")
    }

    fun changeTvChannelToNext() {
        if (smartTvDevice.deviceStatus == "on") smartTvDevice.nextChannel()
        else println("TV is off. Turn it on first.")
    }

    // 11.5: Метод для предыдущего канала
    fun changeTvChannelToPrevious() {
        if (smartTvDevice.deviceStatus == "on") smartTvDevice.previousChannel()
        else println("TV is off. Turn it on first.")
    }

    // 11.5: Вывод информации о ТВ
    fun printSmartTvInfo() {
        if (smartTvDevice.deviceStatus == "on") smartTvDevice.printDeviceInfo()
        else println("TV is off. Turn it on first.")
    }

    fun turnOnLight() {
        deviceTurnOnCount++
        smartLightDevice.turnOn()
    }

    fun turnOffLight() {
        deviceTurnOnCount--
        smartLightDevice.turnOff()
    }

    fun increaseLightBrightness() {
        if (smartLightDevice.deviceStatus == "on") smartLightDevice.increaseBrightness()
        else println("Light is off. Turn it on first.")
    }

    // 11.5: Метод для уменьшения яркости
    fun decreaseLightBrightness() {
        if (smartLightDevice.deviceStatus == "on") smartLightDevice.decreaseBrightness()
        else println("Light is off. Turn it on first.")
    }

    // 11.5: Вывод информации о свете
    fun printSmartLightInfo() {
        if (smartLightDevice.deviceStatus == "on") smartLightDevice.printDeviceInfo()
        else println("Light is off. Turn it on first.")
    }

    fun turnOffAllDevices() {
        turnOffTv()
        turnOffLight()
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

    println("--- Включаем ТВ ---")
    smartHome.turnOnTv()
    
    println("\n--- Тестируем новые методы (Challenge) ---")
    smartHome.decreaseTvVolume()
    smartHome.changeTvChannelToPrevious()
    smartHome.printSmartTvInfo()

    println("\n--- Включаем свет ---")
    smartHome.turnOnLight()
    smartHome.decreaseLightBrightness()
    smartHome.printSmartLightInfo()

    println("\n--- Выключаем ТВ и пробуем изменить громкость ---")
    smartHome.turnOffTv()
    smartHome.decreaseTvVolume()
}