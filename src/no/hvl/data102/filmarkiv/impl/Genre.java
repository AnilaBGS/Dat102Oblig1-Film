package no.hvl.data102.filmarkiv.impl;

public enum Genre {
    ACTION, DRAMA, HISTORY, SCIFI, COMEDY, HORROR, ROMANCE, DARKHORROR;

    public static Genre findGenre(String name){
        for(Genre g : Genre.values()){
            if(g.toString().equals((name.toUpperCase()))){
                return g;
            }
        }
        return null;
    }

}
