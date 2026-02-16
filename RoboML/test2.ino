// --- Auto-generated Arduino Code for RoboML ---

#include <PinChangeInt.h>
#include <PinChangeIntConfig.h>
#include <EEPROM.h>
#include <TimerOne.h>
#include <MotorWheel.h>
#include <Omni4WD.h>

// Configuration des moteurs (Pins standards pour Omni4WD)
MotorWheel wheel1(9, 8, 6, 7, 1);
MotorWheel wheel2(10, 11, 14, 15, 1);
MotorWheel wheel3(3, 2, 4, 5, 1);
MotorWheel wheel4(12, 13, 16, 17, 1);

Omni4WD Omni(&wheel1, &wheel2, &wheel3, &wheel4);

float getUltrasonicDistance() {
  // Simulation d'une valeur de capteur (à remplacer par la lecture réelle si nécessaire)
  return 200.0;
}

float currentSpeed = 50.0; // Vitesse par défaut

float getSafetyBuffer(float baseDist, bool multiplier) {
  float buffer = 0;
  if (multiplier) {
    buffer = (baseDist * 2);
  } else {
    buffer = (baseDist + 5);
  }
  return buffer;
}

void setup() {
  Serial.begin(9600);
  TCCR1B=TCCR1B&0xf8|0x01;
  TCCR2B=TCCR2B&0xf8|0x01;

  // Activation de la régulation PID (standard pour ce robot)
  Omni.PIDEnable(0.31, 0.01, 0, 10);

  // --- Début du programme Entry --- 
  float speed = 100;
  float safeLimit = getSafetyBuffer(10, true);
  currentSpeed = speed * 1;
  while (true) {
    float dist = (getUltrasonicDistance() / 10);
    if ((dist > safeLimit)) {
    Omni.setCarAdvance(currentSpeed); delay((50 * 10) / currentSpeed * 1000); Omni.setCarStop();
  } else {
    Omni.setCarBackoff(currentSpeed); delay((20 * 10) / currentSpeed * 1000); Omni.setCarStop();
    Omni.setCarRotateRight(currentSpeed); delay(90 * 10); Omni.setCarStop();
  }
  }
}
void loop() {
  // Vide car tout est dans le setup
}
