## Getting Started

Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).

### 1. perquè s'atura l'execució al cap d'un temps?
porque llega el momento en el que todos los asistentes se quedan en wait, y al no haber asistentes cancelando reservas, no se liberan plazas y al no liberarse las plazas los asistentes siguen esperando y no se ejecuta el metodo notifyAll que es lo que les avisa de continuar

### 2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos.

Al modificar la probabilidad de reserva y canelación el programa se bloquea más rápido al haber menos probabilidad de cancelar las plazas se llenan más rápido y los asistentes se quedan esperando

if(Math.random() < 0.7f)

Assistent-0 Ha fet una reserva. Plaçes disponibles: 4
Assistent-8 Ha fet una reserva. Plaçes disponibles: 3
Assistent-2 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-5 Ha fet una reserva. Plaçes disponibles: 2
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 2
Assistent-7 Ha fet una reserva. Plaçes disponibles: 0
Assistent-8 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-1 Ha fet una reserva. Plaçes disponibles: 0
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 5
Assistent-8 Ha fet una reserva. Plaçes disponibles: 4
Assistent-2 No ha pogut cancel·lar una reserva inexistent. 4
Assistent-3 Ha fet una reserva. Plaçes disponibles: 3
Assistent-4 Ha fet una reserva. Plaçes disponibles: 2
Assistent-5 Ha fet una reserva. Plaçes disponibles: 1
Assistent-6 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-6 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-9 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-2 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-4 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-7 Ha fet una reserva. Plaçes disponibles: 0
Assistent-5 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-0 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-3 Ha fet una reserva. Plaçes disponibles: 0
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0

if(Math.random() < 0.3>)

Assistent-0 Ha fet una reserva. Plaçes disponibles: 4
Assistent-1 Ha fet una reserva. Plaçes disponibles: 3
Assistent-4 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-2 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-5 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 3
Assistent-8 Ha fet una reserva. Plaçes disponibles: 2
Assistent-3 Ha fet una reserva. Plaçes disponibles: 1
Assistent-1 Ha fet una reserva. Plaçes disponibles: 0
Assistent-3 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-5 Ha fet una reserva. Plaçes disponibles: 0
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-8 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-2 Ha fet una reserva. Plaçes disponibles: 0
Assistent-8 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-8 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-4 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-6 Ha fet una reserva. Plaçes disponibles: 0
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-4 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-9 Ha fet una reserva. Plaçes disponibles: 0
Assistent-2 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-7 Ha fet una reserva. Plaçes disponibles: 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-6 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-8 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-5 Ha fet una reserva. Plaçes disponibles: 0
Assistent-9 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-3 Ha fet una reserva. Plaçes disponibles: 0
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-4 Ha fet una reserva. Plaçes disponibles: 0
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-8 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-2 Ha fet una reserva. Plaçes disponibles: 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-5 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-5 Ha fet una reserva. Plaçes disponibles: 0
Assistent-1 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-3 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-8 Ha fet una reserva. Plaçes disponibles: 0
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-4 Ha cancel·lat una reserva. Plaçes disponibles: 1
Assistent-5 Ha fet una reserva. Plaçes disponibles: 0
Assistent-6 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-7 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-0 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-9 No ha pogut cancel·lar una reserva inexistent. 0
Assistent-3 No ha pogut cancel·lar una reserva inexistent. 0

Por otro lado al modificarlo al 30% el programa tarda un poco más en bloquearse por lo mismo, al haber más asistentes ejecutando el notifyall se despiertan y agarran plaza 

### 3. Per què necessitem una llista d'assistents en lloc d'una variable entera?

necesitamos una lista d
