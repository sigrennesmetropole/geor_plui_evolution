-- CDCRM-2534 : la colonne subject de plui_request est restée en varchar(30) sur les bases
-- existantes (l'élargissement à 130 n'existait que dans le script d'initialisation).
-- La vue detailed_plui_request dépend de subject : on la supprime, on élargit, on la recrée.

DROP VIEW IF EXISTS pluievolution.detailed_plui_request;

ALTER TABLE pluievolution.plui_request ALTER COLUMN subject TYPE varchar(130);

CREATE OR REPLACE VIEW pluievolution.detailed_plui_request
AS
SELECT pr.id,
       pr.comment,
       pr.creation_date,
       pr.geometry,
       pr.initiator,
       pr.object,
       pr.status,
       pr.subject,
       pr.type,
       pr.uuid,
       ga.codeinsee,
       ga.nom AS nom_area,
       pr.redmine_id,
       pr.plui_procedure,
       pr.approbation,
       pr.concertation
FROM pluievolution.plui_request pr
         LEFT JOIN pluievolution.geographic_area ga ON pr.area_id = ga.id;

ALTER TABLE pluievolution.detailed_plui_request
    OWNER TO pluievolution;
