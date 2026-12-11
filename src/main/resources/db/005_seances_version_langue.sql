-- ============================================================================
-- Ajout de la version linguistique sur les seances (VF, VO ou VOSTFR).
--
-- A lancer une fois sur chaque base locale, apres les scripts 002, 003 et 004.
-- Le DEFAULT 'VF' remplit les seances deja existantes.
-- ============================================================================

ALTER TABLE seances
    ADD COLUMN IF NOT EXISTS versionLangue VARCHAR(10) NOT NULL DEFAULT 'VF';

ALTER TABLE seances
    DROP CONSTRAINT IF EXISTS chk_version_langue;

ALTER TABLE seances
    ADD CONSTRAINT chk_version_langue
    CHECK (versionLangue IN ('VF', 'VO', 'VOSTFR'));
