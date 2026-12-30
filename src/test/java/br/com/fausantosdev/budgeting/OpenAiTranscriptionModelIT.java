package br.com.fausantosdev.budgeting;

import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.audio.transcription.AudioTranscriptionResponse;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.ClassPathResource;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "OPEN_API_KEY", matches = "*")
public class OpenAiTranscriptionModelIT {
    @Autowired
    OpenAiAudioTranscriptionModel openAiTranscriptionModel;

    @ParameterizedTest
    @CsvSource({
            "recording1.mp3, 80 reais",
            "recording2.mp3, 845 reais",
            "recording3.mp3, 54 reais"
    })
    public void should_containExpectedKeywords_when_audioFilesAreProcessed(
            String fileName, String expectedKeyword) {

        var audioFile = new ClassPathResource("audio/" + fileName);

        AudioTranscriptionPrompt transcriptionRequest = new AudioTranscriptionPrompt(audioFile);

        AudioTranscriptionResponse response = openAiTranscriptionModel.call(transcriptionRequest);

        String transcription = response.getResult().getOutput();

        assertThat(transcription).isNotEmpty();
        assertThat(transcription).isNotBlank();
        assertThat(transcription).containsIgnoringCase(expectedKeyword);
    }
}
