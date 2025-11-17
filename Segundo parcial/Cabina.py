from Persona import Persona
class Cabina:
    def __init__(self, nroCabina):
        self.__nroCabina = nroCabina
        self.__personasAbordo = []
    def agregarPersona(self, p):
        if(isinstance(p, Persona)):
            if(len(self.__personasAbordo)<=10):
                if(self.pesoTotal()<=850):
                    self.__personasAbordo.append(p)
                else:
                    print("Peso excede mas de 850 kg")
            else:
                print("Cantidad de pasajeros excede los 10")
    
    def pesoTotal(self):
        pesoTotal = 0
        for p in self.__personasAbordo:
            if(isinstance(p, Persona)):
                pesoTotal+=p.getPeso()
        return pesoTotal
    
    def getNroCabina(self, nro):
        return self.__nroCabina
    
    def getPersonasAbordo(self):
        return self.__personasAbordo