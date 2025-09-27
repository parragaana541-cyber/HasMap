/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hasmap;
import java.util.HashMap;
/**
 *
 * @author Usuario
 */
public class HasMap {

    public static void main(String[] args) {
    HashMap<String, Object> informacionPersonal=new HashMap<>();
    informacionPersonal.put("Nombre", "Alex Zambrano");
    informacionPersonal.put("edad", "20");
    informacionPersonal.put("Ciudad","Loja");
    
    System.out.println("Mapa inicial:"+ informacionPersonal);
    
    informacionPersonal.put("Ciudad", "Riobamba");
    informacionPersonal.put("Profesión","Abogado");
    
     System.out.println("Después de modificar ciudad y agregar Profesión:"+ informacionPersonal);
     
     if(!informacionPersonal.containsKey("telefono")){
         informacionPersonal.putIfAbsent("telefono","277264972");
     }
     System.out.println("Después de verificar telefono:"+ informacionPersonal);
     
     informacionPersonal.remove("edad");
     
      System.out.println("/n=== CONTENIDO FINAL DEL MAPA ===" );
      for (String clave: informacionPersonal.keySet()){
           System.out.println(clave +":" + informacionPersonal.get(clave));
      }
      System.out.println("Mapa :"+ informacionPersonal); 
    }
}
