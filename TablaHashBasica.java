public class TablaHashBasica {
    private EntradaHash[] tabla;
    private int capacidad;

    public TablaHashBasica(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new EntradaHash[capacidad];
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    } 

    public void insertar(String clave, String valor) {
        int indice = calcularIndice(clave);

        if (tabla[indice] != null && !tabla[indice].clave.equals(clave)) {
            System.out.println("Colision en cubeta [" + indice + "]: '" + clave
                    + "' reemplaza a '" + tabla[indice].clave + "'");
        }

        tabla[indice] = new EntradaHash(clave, valor);
}

    public String buscar(String clave) {
       int indice = calcularIndice(clave);

       if (tabla[indice] != null && tabla[indice].clave.equals(clave)) {
        return tabla[indice].valor;
    }
    return null;
    }

    public boolean eliminar(String clave) {
        int indice = calcularIndice(clave);

        if (tabla[indice] != null && tabla[indice].clave.equals(clave)) {
            tabla[indice] = null;
            return true;
        }
        return false;
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            if (tabla[i] != null) {
                System.out.println("Cubeta [" + i + "] -> " + tabla[i].clave + " : " + tabla[i].valor);
            } else {
                System.out.println("Cubeta [" + i + "] -> vacia");
            }
        }
    }
}
