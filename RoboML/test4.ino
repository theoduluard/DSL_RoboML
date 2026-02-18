// --- Auto-generated Arduino Code for RoboML ---

#include <PinChangeInt.h>
#include <PinChangeIntConfig.h>
#include <EEPROM.h>
#define _NAMIKI_MOTOR
#include <fuzzy_table.h>
#include <PID_Beta6.h>
#include <MotorWheel.h>
#include <Omni4WD.h>

// Configuration des moteurs (Pins standards pour Omni4WD)
irqISR(irq1, isr1);
MotorWheel wheel1(3, 2, 4, 5, &irq1);
irqISR(irq2, isr2);
MotorWheel wheel2(11, 12, 14, 15, &irq2);
irqISR(irq3, isr3);
MotorWheel wheel3(9, 8, 16, 17, &irq3);
irqISR(irq4, isr4);
MotorWheel wheel4(10, 7, 18, 19, &irq4);

Omni4WD Omni(&wheel1, &wheel2, &wheel3, &wheel4);

float getUltrasonicDistance() {
  // Simulation d'une valeur de capteur
  return 200.0;
}

float currentSpeed = 50.0; // Vitesse par défaut

// Fonction de délai qui maintient le PID actif
void delayWithPID(unsigned long durationMs) {
  unsigned long startTime = millis();
  while (millis() - startTime < durationMs) {
    Omni.PIDRegulate();
    delay(5);
  }
}

void square() {
  Omni.setCarAdvance(currentSpeed); delayWithPID((30 * 10) / currentSpeed * 1000); Omni.setCarStop();
  Omni.setCarRotateRight(currentSpeed); delayWithPID(90 * 9); Omni.setCarStop();
  Omni.setCarAdvance(currentSpeed); delayWithPID((300 * 1) / currentSpeed * 1000); Omni.setCarStop();
  Omni.setCarRotateRight(currentSpeed); delayWithPID(90 * 9); Omni.setCarStop();
  Omni.setCarAdvance(currentSpeed); delayWithPID((30 * 10) / currentSpeed * 1000); Omni.setCarStop();
  Omni.setCarRotateRight(currentSpeed); delayWithPID(90 * 9); Omni.setCarStop();
  Omni.setCarAdvance(currentSpeed); delayWithPID((300 * 1) / currentSpeed * 1000); Omni.setCarStop();
  Omni.setCarRotateRight(currentSpeed); delayWithPID(90 * 9); Omni.setCarStop();
}

void setup() {
  Serial.begin(9600);
  TCCR1B=TCCR1B & 0xf8 | 0x01;
  TCCR2B=TCCR2B & 0xf8 | 0x01;

  // Activation de la régulation PID
  Omni.PIDEnable(0.31, 0.01, 0, 10);

  // --- Début du programme Entry --- 
  currentSpeed = 150 * 1;
  float count = 0;
  while ((count < 5)) {
    count = (count + 1);
    square();
  }
}
void loop() {
  // Vide car tout est dans le setup
}
