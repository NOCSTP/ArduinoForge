package com.example.arduinomod;

import com.fazecast.jSerialComm.SerialPort;

import java.io.OutputStream;

public class ArduinoHandler {
    private static volatile SerialPort port;
    private static volatile OutputStream output;
    private static volatile boolean isConnected = false;

    // Метод ініціалізації (викликаємо при запуску)
    public static void init() {
        if (!ArduinoConfig.ENABLED.get()) return;

        new Thread(() -> {
            String portName = ArduinoConfig.PORT_NAME.get();

            try {
                port = SerialPort.getCommPort(portName);
                port.setComPortParameters(9600, 8, 1, 0);
                // Важливо: ставимо таймаут, щоб гра не зависла, якщо Arduino не відповідає
                port.setComPortTimeouts(SerialPort.TIMEOUT_WRITE_BLOCKING, 100, 0);

                if (port.openPort()) {
                    output = port.getOutputStream();
                    isConnected = true;
                    System.out.println("[ArduinoMod] Успішно підключено до " + portName);

                    // Блимнемо при старті, щоб показати готовність
                    sendSignal('S'); // S - Start
                } else {
                    System.err.println("[ArduinoMod] Не вдалося відкрити порт " + portName + ". Перевірте конфіг.");
                }
            } catch (Exception e) {
                System.err.println("[ArduinoMod] Помилка підключення: " + e.getMessage());
            }
        }).start();
    }

    // Метод відправки сигналу
    public static void sendSignal(char command) {
        if (isConnected && output != null) {
            try {
                output.write(command);
                output.flush();
            } catch (Exception e) {
                System.err.println("[ArduinoMod] Помилка відправки даних.");
                isConnected = false; // Вважаємо, що зв'язок втрачено
                close();
            }
        }
    }

    // Закриття порту (важливо при виході з гри)
    public static void close() {
        if (port != null && port.isOpen()) {
            port.closePort();
            System.out.println("[ArduinoMod] Порт закрито.");
        }
        isConnected = false;
    }
}