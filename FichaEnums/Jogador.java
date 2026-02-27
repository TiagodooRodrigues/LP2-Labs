package FichaEnums;

import FichaEnums.Direccao;

public class Jogador {
    Direccao direccao;

    void setDireccao(Direccao direccao) {
        this.direccao = direccao;
    }
    Direccao getDireccao() {
        return this.direccao;
    }
    void virar(){
        switch (direccao){
            case NORTE : direccao = Direccao.NORDESTE;
            break;
            case NORDESTE : direccao = Direccao.ESTE;
            break;
            case ESTE : direccao = Direccao.SUDESTE;
            break;
            case SUDESTE : direccao = Direccao.SUL;
            break;
            case SUL : direccao = Direccao.SUDOESTE;
            break;
            case SUDOESTE : direccao = Direccao.OESTE;
            break;
            case OESTE : direccao = Direccao.NOROESTE;
            break;
            case NOROESTE : direccao = Direccao.NORTE;
        }
    }
}
