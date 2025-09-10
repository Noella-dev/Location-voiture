<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Page principale</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/principale.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/remix/remixicon.css">
    </head>
    <body>
        <div class="ensemble">
            <!--header-->
            <div id="container">
                <div class="logo">
                    <img src="${pageContext.request.contextPath}/sary/1739849915733.png" alt="">
                </div>
                <ul class="menu">
                    <li><a href="#home"><i class="bx bx-home">Acceuil</i></a></li>
                    <li><a href="#propos"><i class="bx bx-info-circle">A propos</i></a></li>
                    <li><a href="#popular-category"><i class="bx bx-category">Categories</i></a></li>
                    <li><a href="#new-products"><i class="bx bx-search">Listes</i></a></li>
                </ul>
                <a href="${pageContext.request.contextPath}/inscription">S'inscrire</a>
                <a href="${pageContext.request.contextPath}/connecter" class="btn-connex"><i class="bx bx-log-in">Se connecter</i></a>
            </div>        
            <div class="responsive-menu"></div>

            <section id="home">
                <div class="home-present">
                    <div class="home-text">
                        <h5>Bus'Reserve</h5>
                        <span>Lorem ipsum dolor, sit amet consectetur</span>
                        <h1>Lorem ipsum dolor, sit amet consectetur<br>Lorem</h1>
                        <p>Lorem ipsum dolor, sit amet consectetur</p>
                        <a href="#" class="btn">
                            <i class="ri-store-fill"></i>Reserver maintenant
                        </a>
                    </div>
                    <div class="home-img">
                        <img src="${pageContext.request.contextPath}/sary/1739848797888.jpg">
                    </div>
                </div>
                <div class="home-img-person">
                    <img src="${pageContext.request.contextPath}/sary/1739848797902.jpg" width="240px" height="230px" alt="">
                </div>
            </section>

             <!--a propos-->
            <section id="propos">
                <h1 class="titre">A propos</h1>
                <div class="img-desc">
                    <div class="left">
                        <img src="${pageContext.request.contextPath}/sary/1739848797914.jpg" width="400px" height="230px" alt="">
                    </div>
                    <div class="right">
                        <h5>Bus'Reserve</h5>
                        <h3>Lorem ipsum dolor, sit amet consectetur</h3>
                        <p>Lorem ipsum dolor sit amet, consectetur adipisicing elit. Deleniti eveniet repellat non veniam blanditiis nesciunt sed suscipit? Consectetur in est, sint natus saepe similique exercitationem reiciendis expedita! Id, dignissimos in....</p>
                        <a href="#">Voir plus</a>
                    </div>
                </div>
            </section>
            <!--category-->
            <section id="popular-category">
                <h1 class="titre">Les differents Categories</h1>
                <div class="content">
                    <!--box-->
                    <div class="box">
                        <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        <div class="content">
                            <div>
                                <h4>Lorem ipsum dolor</h4>
                                <p>Divers produits d'accessoires comme parfum, des montres, des rouges à levres...</p>
                                <p>Cela un echantillon de notre produits vendues</p>
                                <a href="#">Voir plus</a>
                            </div>
                        </div>
                    </div>
                     <!--box-->
                    <div class="box">
                        <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        <div class="content">
                            <div>
                                <h4>Lorem ipsum dolor</h4>
                                <p>Vous pouvez remplir votre panier par des differents cosmetiques, comme shampooing, masque pour cheveux...</p>
                                <p>Une shampooing naturelles</p>
                                <a href="#">Voir plus</a>
                            </div>
                        </div>
                    </div>
                    <!--box-->
                    <div class="box">
                        <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        <div class="content">
                            <div>
                                <h4>Lorem ipsum dolor</h4>
                                <p>Toutes sortes des pulls sont disponibles chez nous, comme pull a col rond, manteau...</p>
                                <p>Pull à col rond pour hommme</p>
                                <a href="#">Voir plus</a>
                            </div>
                        </div>
                    </div>
                    <!--box-->
                    <div class="box">
                        <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="" >
                        <div class="content">
                            <div>
                                <h4>Lorem ipsum dolor</h4>
                                <p>Robe de soiree, robe classique,robe simple, roube fleuris...</p>
                                <p>Vous pouvez tous en acheter</p>
                                <a href="#">Voir plus</a>
                            </div>
                        </div>
                    </div>

                </div>
            </section>    

             <!--new products-->
            <section id="new-products">
                <h1 class="titre">Lorem ipsum dolor</h1>
                <div class="center-in">
                    <h3>Lorem ipsum dolor</h3>
                    <p>Lorem ipsum dolor,Lorem ipsum dolor</p>
                </div>
                <div class="new-products-content">
                    <div class="row">
                        <div  class="row-img">
                            <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        </div>
                        <h3>Lorem ipsum dolor</h3>
                        <h5>15.000Ar</h5>
                        <div class="r-btnn">
                            <a href="#">
                                Lorem ipsum dolor
                                <i class="ri-shopping-cart-line"></i>
                            </a>
                        </div>
                    </div>
                    <div class="row">
                        <div  class="row-img">
                            <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        </div>
                        <h3>Lorem ipsum dolor</h3>
                        <h5>7.000Ar</h5>
                        <div class="r-btnn">
                            <a href="#">
                                Lorem ipsum dolor
                                <i class="ri-shopping-cart-line"></i>
                            </a>
                        </div>
                    </div>
                    <div class="row">
                        <div  class="row-img">
                            <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        </div>
                        <h3>Lorem ipsum dolor</h3>
                        <h5>12.000Ar</h5>
                        <div class="r-btnn">
                            <a href="#">
                                Lorem ipsum dolor
                                <i class="ri-shopping-cart-line"></i>
                            </a>
                        </div>
                    </div>
                    <div class="row">
                        <div  class="row-img">
                            <img src="${pageContext.request.contextPath}/sary/1739848797937.jpg" alt="">
                        </div>
                        <h3>Lorem ipsum dolor</h3>
                        <h5>30.000Ar</h5>
                        <div class="r-btnn">
                            <a href="#">
                                Lorem ipsum dolor
                                <i class="ri-shopping-cart-line"></i>
                            </a>
                        </div>
                    </div>


                </div>
            </section>
        </div>
    </body>
</html>
