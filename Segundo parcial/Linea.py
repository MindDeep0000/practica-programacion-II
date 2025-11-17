from Cabina import Cabina
from Persona import Persona
class Linea:
    def __init__(self, color):
        self.__color = color
        self.__filaPersonas = [] # Persona
        self.__cabinas = [] # Cabina
        self.__cantidadCabinas = len(self.__cabinas)
        
    
    def agregarAfila(self, p):
        self.__filaPersonas.append(p)
        
    def agregarPersona(self, p, nroX):
        for c in self.__cabinas:
            if(isinstance(c, Cabina)):
                if(c.getNroCabina() == nroX):
                    if(isinstance(p, Persona)):
                        c.agregarPersona(p)
    
    def agregarCabina(self, nroCab):
        cabina = Cabina(nroCab)
        self.__cabinas.append(cabina)
    
    def ingresoTotal(self):
        totalTarifa = 0
        for a in self.__cabinas:
            if(isinstance(a, Cabina)):
                lista = a.getPersonasAbordo()
                for p in lista:
                    if(isinstance(p, Persona)):
                        edad = p.getEdad()
                        if(edad<=25 and edad>60):
                            totalTarifa+=1.5
                        totalTarifa+=3
        return totalTarifa
    
    def getColor(self):
        return self.__color