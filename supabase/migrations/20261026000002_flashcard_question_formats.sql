ALTER TABLE public.flashcards
  ADD COLUMN IF NOT EXISTS question_type text NOT NULL DEFAULT 'multiple_choice';

DO $$
BEGIN
  IF NOT EXISTS (
    SELECT 1
    FROM pg_constraint
    WHERE conname = 'flashcards_question_type_check'
      AND conrelid = 'public.flashcards'::regclass
  ) THEN
    ALTER TABLE public.flashcards
      ADD CONSTRAINT flashcards_question_type_check
      CHECK (question_type IN ('multiple_choice', 'true_false', 'fill_blank', 'short_answer'));
  END IF;
END $$;
