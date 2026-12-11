package com.mycompany.restaurante.Model.Enum;

public enum Ingredientes
{
    I1("ÁLCOOL"),
    I2("BALUT"),
    I3("CÉREBRO"),
    I4("CINZA"),
    I5("ESPONJA"),
    I6("QUEIJO_MOFADO"),
    I7("OLHO"),
    I8("SANGUE"),
    I9("FOLHA_SECA"),
    I10("FRUTA_PODRE"),
    I11("TESTÍCULO"),
    I12("VIDRO"),
    I13("RATO"),
    I14("SAGUESSUGA"),
    I15("SAPO_PEÇONHENTO");
    
    private String ingrediente;
    
    private Ingredientes(String ingrediente)
    {
        this.ingrediente = ingrediente;
    }
           
   public String getIngrediente()
   {
       return ingrediente;
   }
}
