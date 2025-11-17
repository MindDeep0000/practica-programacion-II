from Linea import Linea
from Persona import Persona

class MiTeleferico:
    def __init__(self):
        self.__lineas = []
        self.__cantidadIngresos = 0
    
    def agregarPersonaFila(self, p, linea, cabina):
        if(isinstance(linea, Linea)):
            if(isinstance(p, Persona)):
                linea.agregarAfila(p)
    
    def agregarCabina(self, linea):
        for l in self.__lineas:
            if(isinstance(l, Linea)):
                if(l.getColor() == linea):
                    pass