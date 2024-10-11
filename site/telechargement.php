<head>
    <meta charset="UTF-8">
    <title>Casse-Brique : Téléchargement</title>
    <link rel="stylesheet" href="stylesheet.css">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" href="https://i.ibb.co/4MVTZbK/Cassse-Briique-logo.jpg">
</head>
  
<header>
    <center>
        <img src="https://i.ibb.co/4MVTZbK/Cassse-Briique-logo.jpg">
        <ul id="menu">
            <a href = "index.html"><li>Accueil</li></a>
            <a href = "telechargement.php"><li id="actuel">Téléchargement</li></a>
            <a href = "progression.html"><li>Progression</li></a>
            <a href = "equipe.html"><li>Équipe</li></a>
        </ul>
    </center>
</header>

<body>
    <br>
    <div id="contenu">
        <h1>Téléchargement :</h1>
        <a href="https://moule.informatique.u-paris.fr/longd/projet-pro-casse-brique-2024-25"><h3>Lien du projet</h3></a>
        <div id="sections">
            <un>
            <?php
                $dossier = './releases';
                $fichiers = array_diff(scandir($dossier), array('..', '.'));
                usort($fichiers, function($a, $b) use ($dossier) {
                    return filemtime($dossier . '/' . $b) - filemtime($dossier . '/' . $a);
                });


                $date = '';

                foreach ($fichiers as $file) {
                    $datefichier = date('Y-m-d', filemtime($dossier . '/' . $file));
    
                    if ($datefichier !== $date) {
                        echo '<h3>Fichiers du ' . $datefichier . ' :</h3>';
                        $date = $datefichier;
                    }

                    if(pathinfo($file, PATHINFO_EXTENSION)=="jar") {
                        echo '<li>';
                        echo '<img src="https://static-00.iconduck.com/assets.00/applications-java-icon-2048x2026-4gh120pq.png" width="100px">';
                        echo '<a href="' . $file . '" download> ' . $file . '</a>';
                        echo '</li>';
                    }
                    else {
                        echo '<li>';
                        echo '<img src="https://icon-library.com/images/windows-exe-icon/windows-exe-icon-3.jpg" width=100px>';
                        echo '<a href="' . $file . '" download> ' . $file . '</a>';
                        echo '</li>';
                    }
                }
            ?>
            </un>
        </div>
    </div>
</body>


